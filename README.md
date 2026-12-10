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

## Event-B

Read with `skills/eventb-spec-reading/SKILL.md` against the Web IDL Living Standard of 7 December 2026 in `references/webidl-2026-12-07.html`. Camille text under `eventb/` is the source. Rodin saves are not committed. The registry does not import a reasoned module, and no reasoned module imports `https://hiltonroscoe.com/ns/gufo/eventb-coverage#`. Ontology text stays CC BY 4.0.

The closure document is the declaring file of the leaf's `cov:addressedBy` term. `ontology/definitions.ttl` is `https://hiltonroscoe.com/ns/gufo/webidl#definitions` and imports only the spine, which imports gUFO and markup. `ontology/types.ttl` and `ontology/language.ttl` are not on that chain. `ontology/alignment.ttl` states no `markup:alignsWith` triple. `ontology/references.ttl` records citations and is not an import. DOM, HTML, ECMA-262, ECMA-402, IEEE-754, Infra, and Perl are citations. ECMA-262 has no ontology, so a JavaScript object has no ontology IRI.

Two transitions pass the conflict check. Both use `webidl:OperationInvocation` and `webidl:DictionaryValue`. A supplied dictionary argument and an omitted dictionary argument are different after-states, so each has its own directory.

| Development | Clause | After-state |
|---|---|---|
| `eventb/dictionary-conversion/` | `idl-dictionaries` | `phase ≔ converted` when the argument is supplied. The witness is a dictionary value, not the JavaScript object. |
| `eventb/dictionary-default/` | `idl-operations` | `phase ≔ defaulted` when the argument is omitted. This does not refine the conversion. |

The concrete machines add `convertedFlag` and `defaultedFlag`. Each gluing invariant is `phase=converted⇔convertedFlag=TRUE` or `phase=defaulted⇔defaultedFlag=TRUE`.

These sentences have a closure and are not machines. The rationale prefix is the registry text in `eventb/behavior-coverage.ttl`.

| Clause | Class | Claim |
|---|---|---|
| `idl-dictionaries` | Not imported | Returning a dictionary creates a JavaScript object. ECMA-262 has no ontology IRI. |
| `idl-constructors` | Undetermined | Constructor steps do nothing, initialize `this`, or throw, and the edition does not choose. |
| `idl-attributes` | Undetermined | Read-only assignment is disallowed, ignored, or an exception, and the binding chooses. |
| `idl-operations`, `idl-attributes` | Undetermined | Getter, setter, and method steps are introduced by the host specification. |
| `idl-DOMException` | Not imported | Name and message are `DOMString`, declared in `https://hiltonroscoe.com/ns/gufo/webidl#types`. |
| `idl-DOMException` | Undetermined | The serialized stack is implementation-defined. |
| `idl-DOMException-derived-predefineds` | Not imported | Quota and requested are numeric types in `https://hiltonroscoe.com/ns/gufo/webidl#types`. |
| `idl-stringifiers` | Not imported | The string is `DOMString` or `USVString`, declared in the types document. |
| `idl-indexed-properties` | Undetermined | An index outside the supported range is language-binding specific. |
| `idl-named-properties` | Undetermined | A name outside the supported set is language-binding specific. |

The other addressed clauses are classification or shape. The shape is not a phase. They stay in the OWL modules: the language, the identifier, interfaces, mixins, partials, callback interfaces, members, constants, the attribute and operation declarations, `toJSON`'s JSON-type list, special operations, static members, the overload distinguishability table, iterable and async-iterable declarations, maplike and setlike declarations, namespaces, dictionaries as types, exceptions as interfaces, the exception-name enumeration, enumerations, callback functions, typedefs, platform objects, every IDL type, extended attributes, the three buffer typedefs, `Function`, `VoidFunction`, extensibility, and conformance. Maplike and setlike entries start empty as part of the object. This edition names no event that performs that emptying. A later host modification has no single after-state.

A leaf with no `cov:addressedBy` and no class whose `cov:clauseNumber` equals that leaf has no closure document. The sentence is recorded, and the rationale names no document IRI. There is no machine. Those leaves are `title`, `abstract`, `contents`, `introduction`, `javascript-binding`, `js-environment`, `js-type-mapping`, `js-any`, `js-undefined`, `js-boolean`, `js-integer-types`, `js-byte`, `js-octet`, `js-short`, `js-unsigned-short`, `js-long`, `js-unsigned-long`, `js-long-long`, `js-unsigned-long-long`, `js-integer-types-abstract-ops`, `js-float`, `js-unrestricted-float`, `js-double`, `js-unrestricted-double`, `js-bigint`, `js-DOMString`, `js-ByteString`, `js-USVString`, `js-object`, `js-symbol`, `js-interface`, `js-callback-interface`, `js-dictionary`, `js-enumeration`, `js-callback-function`, `js-nullable-type`, `js-sequence`, `create-sequence-from-iterable`, `js-async-iterable`, `js-async-sequence-iteration`, `js-record`, `js-promise`, `js-promise-manipulation`, `js-promise-examples`, `js-union`, `js-buffer-source-types`, `js-frozen-array`, `create-frozen-array-from-iterable`, `js-observable-array`, `js-extended-attributes`, `AllowResizable`, `AllowShared`, `Clamp`, `CrossOriginIsolated`, `Default`, `EnforceRange`, `Exposed`, `Global`, `NewObject`, `PutForwards`, `Replaceable`, `SameObject`, `SecureContext`, `Unscopable`, `js-legacy-extended-attributes`, `LegacyFactoryFunction`, `LegacyLenientSetter`, `LegacyLenientThis`, `LegacyNamespace`, `LegacyNoInterfaceObject`, `LegacyNullToEmptyString`, `LegacyOverrideBuiltIns`, `LegacyTreatNonObjectAsNull`, `LegacyUnenumerableNamedProperties`, `LegacyUnforgeable`, `LegacyWindowAlias`, `js-security`, `js-overloads`, `js-interfaces`, `interface-object`, `legacy-factory-functions`, `interface-prototype-object`, `named-properties-object`, `named-properties-object-getownproperty`, `named-properties-object-defineownproperty`, `named-properties-object-delete`, `named-properties-object-setprototypeof`, `named-properties-object-preventextensions`, `js-constants`, `js-attributes`, `js-operations`, `js-default-operations`, `js-default-tojson`, `js-stringifier`, `js-iterable`, `js-default-iterator-object`, `js-iterator-prototype-object`, `js-asynchronous-iterable`, `js-default-asynchronous-iterator-object`, `js-asynchronous-iterator-prototype-object`, `js-maplike`, `js-map-size`, `js-map-iterator`, `js-map-entries`, `js-map-keys`, `js-map-values`, `js-map-forEach`, `js-map-get`, `js-map-has`, `js-map-set`, `js-map-delete`, `js-map-clear`, `js-setlike`, `js-set-size`, `js-set-iterator`, `js-set-entries`, `js-set-keys`, `js-set-values`, `js-set-forEach`, `js-set-has`, `js-set-add`, `js-set-delete`, `js-set-clear`, `js-platform-objects`, `platform-object-setprototypeof`, `js-legacy-platform-objects`, `legacy-platform-object-getownproperty`, `legacy-platform-object-set`, `legacy-platform-object-defineownproperty`, `legacy-platform-object-delete`, `legacy-platform-object-preventextensions`, `legacy-platform-object-ownpropertykeys`, `legacy-platform-object-abstract-ops`, `js-observable-arrays`, `js-observable-array-defineProperty`, `js-observable-array-deleteProperty`, `js-observable-array-get`, `js-observable-array-getOwnPropertyDescriptor`, `js-observable-array-has`, `js-observable-array-ownKeys`, `js-observable-array-preventExtensions`, `js-observable-array-set`, `js-observable-array-abstract-operations`, `js-user-objects`, `legacy-callback-interface-object`, `js-invoking-callback-functions`, `js-namespaces`, `namespace-object`, `js-DOMException-specialness`, `js-exception-objects`, `js-creating-throwing-exceptions`, `js-handling-exceptions`, `legacy-constructs`, `referencing`, `priv-sec`, `acknowledgements`, `idl-grammar`, `conventions`, `ipr`, `index-defined-here`, `index-defined-elsewhere`, `normative`, `informative`, and `idl-index`.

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
eventb/                             Camille developments and the coverage registry
.github/workflows/eventb.yml        Rodin proof, not a required gate
```

The JavaScript binding sections and the grammar stay recorded in the OWL coverage. Their Event-B reading is the no-closure list above.
