Implementa step definitions e page objects per wishlist.feature.
Vincoli: NON modificare i file .feature; selettori solo [data-testid]
(se mancano nel frontend, aggiungili ai componenti React in una modifica
separata e elencamela); wait espliciti; riusa gli step già esistenti.
Poi esegui `mvn test -Dcucumber.filter.tags=@wishlist` e itera sui
fallimenti finché la suite non passa. Fermati e chiedimi conferma prima
di qualunque modifica fuori da src/test/ e dai data-testid.