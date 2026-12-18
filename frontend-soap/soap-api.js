// soap-api.js - Module SOAP partagé entre index.html, ajouter.html et modifier.html
const SOAP_URL = 'http://localhost:8083/ws';
const NS = 'http://uasz.sn' + '/personnes';
const SOAP_ENV = 'http://' + 'schemas.xmlsoap.org/soap/envelope/';

function echapperXml(texte) {
  return String(texte)
    .replace(/&/g, '&amp;')
    .replace(/</g, '&lt;')
    .replace(/>/g, '&gt;');
}

async function envoyerSoap(corpsXml) {
  const enveloppe = `<?xml version="1.0" encoding="UTF-8"?>
<soapenv:Envelope xmlns:soapenv="${SOAP_ENV}" xmlns:tns="${NS}">
   <soapenv:Header/>
   <soapenv:Body>
      ${corpsXml}
   </soapenv:Body>
</soapenv:Envelope>`;

  const reponse = await fetch(SOAP_URL, {
    method: 'POST',
    headers: { 'Content-Type': 'text/xml; charset=utf-8' },
    body: enveloppe
  });

  const texteXml = await reponse.text();
  const doc = new DOMParser().parseFromString(texteXml, 'text/xml');

  if (!reponse.ok || doc.getElementsByTagNameNS('*', 'Fault').length > 0) {
    const faultNode =
      doc.getElementsByTagNameNS('*', 'faultstring')[0] ||
      doc.getElementsByTagName('faultstring')[0];
    throw new Error(faultNode?.textContent || `Erreur serveur SOAP (${reponse.status})`);
  }

  return doc;
}

function lirePersonne(node) {
  const lire = (tag) =>
    node.getElementsByTagNameNS(NS, tag)[0]?.textContent ||
    node.getElementsByTagName(tag)[0]?.textContent ||
    '';

  return {
    id: Number(lire('id')),
    nom: lire('nom'),
    prenom: lire('prenom'),
    dateNaissance: lire('dateNaissance'),
    adresse: lire('adresse'),
    telephone: lire('telephone')
  };
}

const soapApi = {
  async lister() {
    const doc = await envoyerSoap('<tns:listerPersonnesRequest/>');
    const nodes = doc.getElementsByTagNameNS(NS, 'personne');
    return Array.from(nodes).map(lirePersonne);
  },

  async rechercher(id) {
    const corps = `<tns:rechercherPersonneRequest><tns:id>${Number(id)}</tns:id></tns:rechercherPersonneRequest>`;
    const doc = await envoyerSoap(corps);
    const node = doc.getElementsByTagNameNS(NS, 'personne')[0];
    return node ? lirePersonne(node) : null;
  },

  async ajouter(p) {
    const corps = `<tns:ajouterPersonneRequest>
      <tns:nom>${echapperXml(p.nom)}</tns:nom>
      <tns:prenom>${echapperXml(p.prenom)}</tns:prenom>
      <tns:dateNaissance>${echapperXml(p.dateNaissance)}</tns:dateNaissance>
      <tns:adresse>${echapperXml(p.adresse)}</tns:adresse>
      <tns:telephone>${echapperXml(p.telephone)}</tns:telephone>
    </tns:ajouterPersonneRequest>`;
    const doc = await envoyerSoap(corps);
    return Number(doc.getElementsByTagNameNS(NS, 'id')[0]?.textContent || 0);
  },

  async modifier(p) {
    const corps = `<tns:modifierPersonneRequest>
      <tns:id>${Number(p.id)}</tns:id>
      <tns:nom>${echapperXml(p.nom)}</tns:nom>
      <tns:prenom>${echapperXml(p.prenom)}</tns:prenom>
      <tns:dateNaissance>${echapperXml(p.dateNaissance)}</tns:dateNaissance>
      <tns:adresse>${echapperXml(p.adresse)}</tns:adresse>
      <tns:telephone>${echapperXml(p.telephone)}</tns:telephone>
    </tns:modifierPersonneRequest>`;
    const doc = await envoyerSoap(corps);
    return doc.getElementsByTagNameNS(NS, 'succes')[0]?.textContent === 'true';
  },

  async supprimer(id) {
    const corps = `<tns:supprimerPersonneRequest><tns:id>${Number(id)}</tns:id></tns:supprimerPersonneRequest>`;
    const doc = await envoyerSoap(corps);
    return doc.getElementsByTagNameNS(NS, 'succes')[0]?.textContent === 'true';
  }
};
