Feature: je verifie la page de register 
 Entant que utlisateur je souhaite m insrcire  au site mercury

  @register
  Scenario:  je verifie la page register 
  Given je me connecte sur l application Mercury 
  When je sasie First Name "baccouchi"
  And je saisie le Last Name	 "oumaima"
  And je saisie Phone "99709587"
  And je saisie Email "oumaimabacouchi@gmail.com"
  And je saisie Address "Ariana"
  And je saisie City "ariana"
  And je saisie State/Province:	
  And je saisie Postal Code: 2087
  And je saisie	Country "tunis"
  And je saisie User Name:	"oumaima"
  And je saisie Password:	"oumaima2025"
  And je saisie Confirm Passwor "oumaima2025"
  And je clique sur le bouton "Submit" 
  Then je me redirige vers la page register "Thank you for registering. You may now sign-in using the user name and password you've just entered.. You may now sign-in using the user name and password you've just entered."


  
  