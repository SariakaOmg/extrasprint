# extrasprint

sudo update-alternatives --config java
sudo update-alternatives --config javac

chmod +x run.sh
./run.sh


# config apache2 :

Ajouter un port :

sudo nano /etc/apache2/ports.conf

Listen 78

Creer le virtual host du cdn :

sudo nano /etc/apache2/sites-available/cdn.conf

<VirtualHost *:78>
    ServerName cdn.localhost
    DocumentRoot /usr/local/cdn

    <Directory /usr/local/cdn>
        Options -Indexes
        Require all granted
    </Directory>
</VirtualHost>

Activer et redemarrer :

sudo a2ensite cdn
sudo apache2ctl configtest      # doit afficher "Syntax OK"
sudo systemctl restart apache2

sudo chmod -R o+rX /usr/local/cdn

curl -I http://cdn.localhost:78/patient/PAT0/qrcode.jpeg

# Avertissement AH00558 :
## Supprimer l'avertissement (facultatif) :
echo "ServerName localhost" | sudo tee /etc/apache2/conf-available/servername.conf
sudo a2enconf servername
sudo systemctl reload apache2

## Vérifier que le CDN fonctionne :
sudo systemctl status apache2 --no-pager | head -5
curl -I http://cdn.localhost:78/patient/PAT0/qrcode.jpeg


30 nov 2026 :

    Todo Patient :
    - rehefa miscanne de misy a propos an'i : 
    - affichena ilay qr code : 
    - API MAKA PATIENT , ahoana ni isecirusena an ilay api 

    
    Probleme :
    - atao post ilay url :
    - de le body asiana id = PAT0 OHATRA ;

    Todo Clustering :
    - manao application web mampiasa an le proxy : 
    - 

Application WEB Mampiasa proxy :
    - 




redemarrage tomcat correctement : 
/opt/tomcat/bin/shutdown.sh
/opt/tomcat/bin/startup.sh

ss -ltnp | grep 8081
curl -v http://localhost:8081/Extra/Getall



- misauvegarde anaty base : 

RABBIT MQ : 
[MESSAGE BROKER] 
Producer (d un message)
    -  envoie un message a partir d un queue/dans un queur
Consumer (d un message)
    -   recoi un message a partir d'un queue
amin ity id iray / message de iny no alaina sy anao qr code 


asiana consultation dokotera
paramatre -> temperature, tension arterielle, pousse
ordonance
consultation 
-> qr code -> kitihana de mamoaka ny ordonance sy parametre an le olla , aiza le etablissement nanao azy, (consultation table de jointure ), Consultation iray : parametre 1 , ordonance 1(posologie medoc(1 maraina , 1 hariva, miampy duree oe firy jours mihinanana an ity fanafody ity))
Entite : fanafody : 

Page iray manao consultation -> misafidy dokotera, etab, patient => ity no parametre-> ity no ordonance

ampiana an ilay liste consultation ilay contenu qr code

ToDo:
    - Ampiana renseignement amin'ilay Patient : 
        - liste de consultation rehetra nataony :
    - Page Manao Consultation:
        - inserer consultation :
        - le mdecin se connecte

Todo A verifier :
 - ILay pousse zero foana / et aussi la duree de consommation: ok
 - Apres l ajout de consultation il y a quoi ? : ok
 - Vers Modifier consultation : ok
 - A tester :


TP Janvier :
    - Pipeline donnee : Lalana donnee , Capture donnee -> traitement -> utilisateurs finaux 

Application/Utilisation de donnee :
1_Standard 
2_Machine Learning (Classification, prediction) => 
3_DataWareHouse(Anaty base de donnee relationnelle)=> tableau de bord => 
4_Big Data

Etape 1 : Collecte / Ingestion
- Source de Donnee : fichier, base , ..
- Manala Doublon  : 
    - oe Ralolona est meme client que Ralolla
- Mamorona id unique pour chaque fournisseur unique


Migenerer anaty base sql , postgres sql, excel
 Mysql :
    Id_forns, libelle,addresse,Cat_frns(SA, SARL, SARLU , vide (si ce n est pas societe)), date naissance, genre
 PostgresSQl :
    Id, Nom, prenom, Societe, Date naissance, Lieu naissance, addresse, tel
 Excel :
    nif, stat, cin , libelle, tel


