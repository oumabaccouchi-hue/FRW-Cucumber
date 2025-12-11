

Feature: je verifie la page de connexion 
 Entant que utlisateur je souhaite me connexcter au site mercury

  @connexion
  Scenario:  je verifie la page de connexion 
  Given je me connecte sur l application Mercury 
  When je sasie leusername "test"
  And je saisie le password "test"
  And je clique sur le bouton Submit 
  Then je me redirige vers la page home "Login Successfully"

  
  
   

  

