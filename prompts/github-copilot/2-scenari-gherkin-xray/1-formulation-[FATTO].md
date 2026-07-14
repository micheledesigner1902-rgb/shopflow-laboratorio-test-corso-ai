Sei un senior QA esperto di BDD. Dai seguenti esempi emersi in discovery:
<incolla gli esempi del trio>
genera src/test/resources/features/wishlist.feature:
- scenari dichiarativi in italiano, max 6 step ciascuno
- Scenario Outline dove variano solo i dati
- tag @wishlist @REQ_PROJ-105 su ogni scenario
- includi almeno 2 scenari negativi e 1 caso limite
- se un criterio di accettazione è ambiguo, NON inventare: aggiungi un
  commento "# TODO: chiarire con il PO — <domanda>"
Alla fine elenca gli step che non esistono ancora in steps/.