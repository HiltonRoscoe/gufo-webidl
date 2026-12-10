# gUFO-Web IDL

A gUFO specification ontology. Namespace `https://hiltonroscoe.com/ns/gufo/webidl#`. Turtle prefix `webidl`.

The gate is `com.hiltonroscoe.gufo:gufo-harness`. This repository does not vendor gUFO or the gUFO shapes. `Bundled.gufoOntology()` and `Bundled.gufoShapes()` supply them. Manifest and registry terms are `https://hiltonroscoe.com/ns/gufo/coverage#`, prefix `cov`, from `com.hiltonroscoe.gufo:gufo-coverage`. Clause and coverage individuals stay in this namespace. The spine declares `cov:clauseNumber` and does not import the vocabulary. Glossary generation, content-model automata, and infoset lowering are not part of the harness. Add them here only when this specification needs them.


The modeled edition is the Web IDL Living Standard, last updated 7 December 2026, revision `99ebca57cfef5f0e751c4171e46bff011b52278d`. The pinned copy is `references/webidl-2026-12-07.html`. No corrigendum or erratum is incorporated. The catalog track URL <https://heycam.github.io/webidl/> relocates to this living standard. The Candidate Recommendation of 8 March 2016 and the Proposed Recommendation of 15 September 2016 are earlier family editions. This text does not cite them, and this ontology does not import them.

The spine imports gUFO and `https://hiltonroscoe.com/ns/gufo/markup#` only. Normative references of the pinned text, and the decision for each, are in `docs/clause-map.md`. The ontology is CC BY 4.0. See `LICENSE`.

The gate re-extracts each `.html`, `.htm`, `.xhtml`, `.xml`, and `.txt` file in `references/` and compares it with `ontology/extracted-manifest.txt` and `ontology/provisions.tsv`. `gufo-harness-html` is a test dependency. A PDF edition adds `com.hiltonroscoe.gufo:gufo-harness-pdf` and is not part of that comparison.


```powershell
.\ci\gate.ps1
```

The gate is the OWL 2 DL profile, HermiT consistency and coherence, gUFO SHACL, the competency catalog, and a coverage entry for every leaf. `cq/foundational-cq.ttl` is the question list. A negative is an inconsistency probe or an asserted `owl:disjointWith`. A phase passes only when all of them pass. The sibling checkout `../gufo-markup` supplies the markup import.

Definitions in the Turtle are original wording. `webidl:specQuote` is declared and unused.

When the gate fails, use `skills/ontology-inconsistency-triage/`. Fix a modeling error. Stop when the specification text does not force the reading.


```
references/webidl-2026-12-07.html   pinned edition (PDF files are gitignored)
ontology/foundational.ttl           spine. Imports gUFO and markup. No domain class
ontology/language.ttl               language, fragment, conformance, binding rule-set
ontology/definitions.ttl            interfaces, members, exceptions
ontology/types.ttl                  IDL types and extended attributes
ontology/model-abox.ttl             one fragment, one mixin, one exception object
ontology/alignment.ttl              no alignsWith triple
ontology/references.ttl             citation records, not loaded by the reasoner
ontology/clauses.ttl                leaf manifest
ontology/coverage.ttl               one Coverage- entry per leaf
ontology/extracted-manifest.txt     re-extraction of references/
ontology/provisions.tsv             requirement rows from that extraction
cq/foundational-cq.ttl              questions the gate executes
docs/clause-map.md                  clause to phase map and reference rows
```

The JavaScript binding sections are recorded. OWL 2 DL cannot state those ordered internal-method steps. The grammar section is recorded for the same reason: the edition's grammar nodes are not bracketed productions, and the definition classes stand for the nonterminals.
