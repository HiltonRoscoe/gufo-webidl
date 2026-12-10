# Clause-to-phase map

Web IDL Living Standard, last updated 7 December 2026, revision `99ebca57cfef5f0e751c4171e46bff011b52278d`. Bikeshed `a035d7dc6`. The pinned copy is `references/webidl-2026-12-07.html`.

The catalog track URL <https://heycam.github.io/webidl/> is a relocation notice for this living standard. The graph's note that the heycam URL has no normative-references section describes that stub. The rows below are the normative references of the pinned text.

Earlier family editions, not cited by this text and not imported:

- Web IDL Level 1, Candidate Recommendation, 8 March 2016, <https://www.w3.org/TR/2016/CR-WebIDL-1-20160308/>
- Web IDL Level 1, Proposed Recommendation, 15 September 2016, <https://www.w3.org/TR/2016/PR-WebIDL-1-20160915/>

No corrigendum or erratum is incorporated. The extractor reports no bracketed productions. Grammar nodes in the edition are not separate manifest rows. The grammar section is recorded, and the nonterminals are the definition classes.

## How this ontology refers to others

The spine imports `http://purl.org/nemo/gufo#` and `https://hiltonroscoe.com/ns/gufo/markup#` only. Those two imports are not reference-table rows. `gufo-webidl` depends on `gufo-dom` in the family catalog. That edge is not an import.

| Document | Cited edition | Ontology and modeled edition | Test and row |
|---|---|---|---|
| DOM | DOM Living Standard, <https://dom.spec.whatwg.org/> | `https://hiltonroscoe.com/ns/gufo/dom#` models DOM Standard Review Draft, 15 June 2020 | T2. Citation in `ontology/references.ttl`. Not an import. Not a subclass. A platform object is not a DOM node: this owner axiom is false of `webidl:PlatformObject`: a node is in a tree. No `markup:alignsWith` |
| HTML | HTML Living Standard, <https://html.spec.whatwg.org/multipage/> | `https://hiltonroscoe.com/ns/gufo/html#` models HTML5, W3C Recommendation, 28 October 2014 | T2. Citation. Not an import. Not a subclass. An interface is not an HTML element: this owner axiom is false of `webidl:Interface`: an element has a content model. No `markup:alignsWith` |
| ECMA-262 | ECMAScript Language Specification, <https://tc39.es/ecma262/multipage/> | no ontology | T4. Citation. The binding is `webidl:JavaScriptBinding`. No ECMAScript class is declared here |
| ECMA-402 | ECMAScript Internationalization API Specification, <https://tc39.es/ecma402/> | no ontology | T4. Citation. No class of that document is declared here |
| IEEE-754 | IEEE Standard for Floating-Point Arithmetic, 22 July 2019 | no ontology | T4. Citation. `webidl:FloatType` stays in this namespace |
| Infra | Infra Living Standard, <https://infra.spec.whatwg.org/> | no ontology | T4. Citation. No Infra list, map, or string class is declared here |
| Perl regular expressions | Perl 5.8.8, February 2006 | no ontology | T4. Citation. The identifier class does not restate the engine |
| Web IDL | this standard | this ontology | The publication defines the language. Not a citation of another ontology |
| Namespaces in XML 1.0 | Third Edition, 8 December 2009, non-normative in this edition | `https://hiltonroscoe.com/ns/gufo/xmlns#` models that edition | Not incorporated. Not an import. Not an alignment |

T3 does not apply. This text does not say that the 15 June 2020 DOM axioms, or the 28 October 2014 HTML5 axioms, hold for the living standards.

`ontology/alignment.ttl` is the only module that could state `markup:alignsWith`. It states no triple. `ontology/references.ttl` imports `https://hiltonroscoe.com/ns/gufo/citation#`. The spine does not.

## Phases

| Phase | Module | What it holds |
|---|---|---|
| P1 | `ontology/foundational.ttl` | Spine. No domain class |
| P2 | `ontology/language.ttl` | Language, fragment, identifier, conformance, binding rule-set, constraint, violation |
| P3 | `ontology/definitions.ttl` | Interfaces, mixins, dictionaries, members, exceptions |
| P4 | `ontology/types.ttl` | IDL types, typedefs, extended attributes, exception names |
| P5 | recorded leaves | JavaScript binding steps. Ordered internal methods stay recorded |

Examples are in `ontology/model-abox.ttl`. One mixin is not an interface. One platform object is not a dictionary value.

## Leaves

244 leaves. A parent whose own opening is at least 200 characters is a leaf. Shorter parents stay in the manifest with `isLeaf false`.

| Phase | Section id | Heading | Status | Term |
|---|---|---|---|---|
| P2 | `title` | Web IDL | recorded | recorded |
| P2 | `abstract` | Abstract | recorded | recorded |
| P2 | `contents` | Table of Contents | recorded | recorded |
| P2 | `introduction` | 1.   Introduction | recorded | recorded |
| P2 | `idl` | 2.   Interface definition language | encoded | `webidl:WebIdl` |
| P2 | `idl-names` | 2.1.   Names | encoded | `webidl:Identifier` |
| P3 | `idl-interfaces` | 2.2.   Interfaces | encoded | `webidl:Interface` |
| P3 | `idl-interface-mixins` | 2.3.   Interface mixins | encoded | `webidl:InterfaceMixin` |
| P3 | `using-mixins-and-partials` | 2.3.1.   Using mixins and partials | encoded | `webidl:Partial` |
| P3 | `idl-callback-interfaces` | 2.4.   Callback interfaces | encoded | `webidl:CallbackInterface` |
| P3 | `idl-members` | 2.5.   Members | encoded | `webidl:Member` |
| P3 | `idl-constants` | 2.5.1.   Constants | encoded | `webidl:Constant` |
| P3 | `idl-attributes` | 2.5.2.   Attributes | encoded | `webidl:AttributeDeclaration` |
| P3 | `idl-operations` | 2.5.3.   Operations | encoded | `webidl:Operation` |
| P3 | `idl-tojson-operation` | 2.5.3.1.   toJSON | encoded | `webidl:ToJsonOperation` |
| P3 | `idl-constructors` | 2.5.4.     Constructor operations | encoded | `webidl:Constructor` |
| P3 | `idl-stringifiers` | 2.5.5.   Stringifiers | encoded | `webidl:Stringifier` |
| P3 | `idl-special-operations` | 2.5.6.   Special operations | encoded | `webidl:SpecialOperation` |
| P3 | `idl-indexed-properties` | 2.5.6.1.   Indexed properties | encoded | `webidl:IndexedProperty` |
| P3 | `idl-named-properties` | 2.5.6.2.   Named properties | encoded | `webidl:NamedProperty` |
| P3 | `idl-static-attributes-and-operations` | 2.5.7.   Static attributes and operations | encoded | `webidl:StaticMember` |
| P3 | `idl-overloading` | 2.5.8.   Overloading | encoded | `webidl:OverloadSet` |
| P3 | `idl-overloading-vs-union` | 2.5.8.1.   Overloading vs. union types | encoded | `webidl:OverloadSet` |
| P3 | `idl-iterable` | 2.5.9.   Iterable declarations | encoded | `webidl:IterableDeclaration` |
| P3 | `idl-async-iterable-declaration` | 2.5.10.     Asynchronously iterable declarations | encoded | `webidl:AsyncIterableDeclaration` |
| P3 | `idl-maplike` | 2.5.11.   Maplike declarations | encoded | `webidl:MaplikeDeclaration` |
| P3 | `idl-setlike` | 2.5.12.   Setlike declarations | encoded | `webidl:SetlikeDeclaration` |
| P3 | `idl-namespaces` | 2.6.   Namespaces | encoded | `webidl:Namespace` |
| P3 | `idl-dictionaries` | 2.7.   Dictionaries | encoded | `webidl:Dictionary` |
| P3 | `idl-exceptions` | 2.8.   Exceptions | encoded | `webidl:ExceptionInterface` |
| P3 | `idl-DOMException-error-names` | 2.8.1.   Base   DOMException   error names | encoded | `webidl:ExceptionName` |
| P3 | `idl-DOMException-derived-interfaces` | 2.8.2.     DOMException   derived interfaces | encoded | `webidl:ExceptionInterface` |
| P3 | `idl-DOMException-derived-predefineds` | 2.8.3.     Predefined   DOMException   derived interfaces | encoded | `webidl:QuotaExceededError` |
| P3 | `idl-enums` | 2.9.   Enumerations | encoded | `webidl:Enumeration` |
| P3 | `idl-callback-functions` | 2.10.   Callback functions | encoded | `webidl:CallbackFunction` |
| P3 | `idl-typedefs` | 2.11.   Typedefs | encoded | `webidl:Typedef` |
| P3 | `idl-objects` | 2.12.   Objects implementing interfaces | encoded | `webidl:PlatformObject` |
| P4 | `idl-types` | 2.13.   Types | encoded | `webidl:IdlType` |
| P4 | `idl-any` | 2.13.1.     any | encoded | `webidl:anyType` |
| P4 | `idl-undefined` | 2.13.2.     undefined | encoded | `webidl:undefinedType` |
| P4 | `idl-boolean` | 2.13.3.     boolean | encoded | `webidl:booleanType` |
| P4 | `idl-byte` | 2.13.4.     byte | encoded | `webidl:byte` |
| P4 | `idl-octet` | 2.13.5.     octet | encoded | `webidl:octet` |
| P4 | `idl-short` | 2.13.6.     short | encoded | `webidl:short` |
| P4 | `idl-unsigned-short` | 2.13.7.     unsigned short | encoded | `webidl:unsignedShort` |
| P4 | `idl-long` | 2.13.8.     long | encoded | `webidl:long` |
| P4 | `idl-unsigned-long` | 2.13.9.     unsigned long | encoded | `webidl:unsignedLong` |
| P4 | `idl-long-long` | 2.13.10.     long long | encoded | `webidl:longLong` |
| P4 | `idl-unsigned-long-long` | 2.13.11.     unsigned long long | encoded | `webidl:unsignedLongLong` |
| P4 | `idl-float` | 2.13.12.     float | encoded | `webidl:float` |
| P4 | `idl-unrestricted-float` | 2.13.13.     unrestricted float | encoded | `webidl:unrestrictedFloat` |
| P4 | `idl-double` | 2.13.14.     double | encoded | `webidl:double` |
| P4 | `idl-unrestricted-double` | 2.13.15.     unrestricted double | encoded | `webidl:unrestrictedDouble` |
| P4 | `idl-bigint` | 2.13.16.   bigint | encoded | `webidl:bigintType` |
| P4 | `idl-DOMString` | 2.13.17.     DOMString | encoded | `webidl:DOMString` |
| P4 | `idl-ByteString` | 2.13.18.     ByteString | encoded | `webidl:ByteString` |
| P4 | `idl-USVString` | 2.13.19.     USVString | encoded | `webidl:USVString` |
| P4 | `idl-object` | 2.13.20.     object | encoded | `webidl:objectType` |
| P4 | `idl-symbol` | 2.13.21.   symbol | encoded | `webidl:symbolType` |
| P3 | `idl-interface` | 2.13.22.   Interface types | encoded | `webidl:Interface` |
| P3 | `idl-callback-interface` | 2.13.23.   Callback interface types | encoded | `webidl:CallbackInterface` |
| P3 | `idl-dictionary` | 2.13.24.   Dictionary types | encoded | `webidl:Dictionary` |
| P3 | `idl-enumeration` | 2.13.25.   Enumeration types | encoded | `webidl:Enumeration` |
| P3 | `idl-callback-function` | 2.13.26.   Callback function types | encoded | `webidl:CallbackFunction` |
| P4 | `idl-nullable-type` | 2.13.27.   Nullable types —  T ? | encoded | `webidl:NullableType` |
| P4 | `idl-sequence` | 2.13.28.     Sequence types — sequence< T > | encoded | `webidl:SequenceType` |
| P4 | `idl-async-iterable-type` | 2.13.29.   Async sequence types — async_sequence< T > | encoded | `webidl:AsyncSequenceType` |
| P4 | `idl-record` | 2.13.30.   Record types — record< K ,  V > | encoded | `webidl:RecordType` |
| P4 | `ref-for-map-getting-the-values④` | " id="idl-promise"> 2.13.31.     Promise types — Promise< T > | encoded | `webidl:PromiseType` |
| P4 | `idl-union` | 2.13.32.   Union types | encoded | `webidl:UnionType` |
| P4 | `idl-annotated-types` | 2.13.33.   Annotated types | encoded | `webidl:AnnotatedType` |
| P4 | `idl-buffer-source-types` | 2.13.34.   Buffer source types | encoded | `webidl:BufferSourceType` |
| P4 | `prod-BufferRelatedType` | " id="idl-frozen-array"> 2.13.35.     Frozen array types — FrozenArray< T > | encoded | `webidl:FrozenArrayType` |
| P4 | `ref-for-sequence-type①⓪` | " id="idl-observable-array"> 2.13.36.   Observable array types — ObservableArray< T > | encoded | `webidl:ObservableArrayType` |
| P3 | `idl-extended-attributes` | 2.14.   Extended attributes | encoded | `webidl:ExtendedAttribute` |
| P5 | `javascript-binding` | 3.     JavaScript binding | recorded | recorded |
| P5 | `js-environment` | 3.1.     JavaScript environment | recorded | recorded |
| P5 | `js-type-mapping` | 3.2.     JavaScript type mapping | recorded | recorded |
| P5 | `js-any` | 3.2.1.     any | recorded | recorded |
| P5 | `js-undefined` | 3.2.2.           undefined | recorded | recorded |
| P5 | `js-boolean` | 3.2.3.     boolean | recorded | recorded |
| P5 | `js-integer-types` | 3.2.4.     Integer types | recorded | recorded |
| P5 | `js-byte` | 3.2.4.1.     byte | recorded | recorded |
| P5 | `js-octet` | 3.2.4.2.     octet | recorded | recorded |
| P5 | `js-short` | 3.2.4.3.     short | recorded | recorded |
| P5 | `js-unsigned-short` | 3.2.4.4.     unsigned short | recorded | recorded |
| P5 | `js-long` | 3.2.4.5.     long | recorded | recorded |
| P5 | `js-unsigned-long` | 3.2.4.6.     unsigned long | recorded | recorded |
| P5 | `js-long-long` | 3.2.4.7.     long long | recorded | recorded |
| P5 | `js-unsigned-long-long` | 3.2.4.8.     unsigned long long | recorded | recorded |
| P5 | `js-integer-types-abstract-ops` | 3.2.4.9.     Abstract operations | recorded | recorded |
| P5 | `js-float` | 3.2.5.     float | recorded | recorded |
| P5 | `js-unrestricted-float` | 3.2.6.     unrestricted float | recorded | recorded |
| P5 | `js-double` | 3.2.7.     double | recorded | recorded |
| P5 | `js-unrestricted-double` | 3.2.8.     unrestricted double | recorded | recorded |
| P5 | `js-bigint` | 3.2.9.     bigint | recorded | recorded |
| P5 | `js-DOMString` | 3.2.10.     DOMString | recorded | recorded |
| P5 | `js-ByteString` | 3.2.11.     ByteString | recorded | recorded |
| P5 | `js-USVString` | 3.2.12.     USVString | recorded | recorded |
| P5 | `js-object` | 3.2.13.     object | recorded | recorded |
| P5 | `js-symbol` | 3.2.14.     symbol | recorded | recorded |
| P5 | `js-interface` | 3.2.15.     Interface types | recorded | recorded |
| P5 | `js-callback-interface` | 3.2.16.     Callback interface types | recorded | recorded |
| P5 | `js-dictionary` | 3.2.17.     Dictionary types | recorded | recorded |
| P5 | `js-enumeration` | 3.2.18.     Enumeration types | recorded | recorded |
| P5 | `js-callback-function` | 3.2.19.     Callback function types | recorded | recorded |
| P5 | `js-nullable-type` | 3.2.20.     Nullable types —  T ? | recorded | recorded |
| P5 | `js-sequence` | 3.2.21.     Sequences — sequence< T > | recorded | recorded |
| P5 | `create-sequence-from-iterable` | 3.2.21.1.   Creating a sequence from an iterable | recorded | recorded |
| P5 | `js-async-iterable` | 3.2.22.   Async sequences — async_sequence< T > | recorded | recorded |
| P5 | `js-async-sequence-iteration` | 3.2.22.1.   Iterating async sequences | recorded | recorded |
| P5 | `js-record` | 3.2.23.     Records — record< K ,  V > | recorded | recorded |
| P5 | `js-promise` | 3.2.24.     Promise types — Promise< T > | recorded | recorded |
| P5 | `js-promise-manipulation` | 3.2.24.1.     Creating and manipulating Promises | recorded | recorded |
| P5 | `js-promise-examples` | 3.2.24.2.     Examples | recorded | recorded |
| P5 | `js-union` | 3.2.25.     Union types | recorded | recorded |
| P5 | `js-buffer-source-types` | 3.2.26.     Buffer source types | recorded | recorded |
| P5 | `js-frozen-array` | 3.2.27.     Frozen arrays — FrozenArray< T > | recorded | recorded |
| P5 | `create-frozen-array-from-iterable` | 3.2.27.1.   Creating a frozen array from an iterable | recorded | recorded |
| P5 | `js-observable-array` | 3.2.28.     Observable arrays — ObservableArray< T > | recorded | recorded |
| P5 | `js-extended-attributes` | 3.3.     Extended attributes | recorded | recorded |
| P5 | `AllowResizable` | 3.3.1.   [AllowResizable] | recorded | recorded |
| P5 | `AllowShared` | 3.3.2.   [AllowShared] | recorded | recorded |
| P5 | `Clamp` | 3.3.3.   [Clamp] | recorded | recorded |
| P5 | `CrossOriginIsolated` | 3.3.4.   [CrossOriginIsolated] | recorded | recorded |
| P5 | `Default` | 3.3.5.   [Default] | recorded | recorded |
| P5 | `EnforceRange` | 3.3.6.   [EnforceRange] | recorded | recorded |
| P5 | `Exposed` | 3.3.7.   [Exposed] | recorded | recorded |
| P5 | `Global` | 3.3.8.     [Global] | recorded | recorded |
| P5 | `NewObject` | 3.3.9.   [NewObject] | recorded | recorded |
| P5 | `PutForwards` | 3.3.10.   [PutForwards] | recorded | recorded |
| P5 | `Replaceable` | 3.3.11.   [Replaceable] | recorded | recorded |
| P5 | `SameObject` | 3.3.12.   [SameObject] | recorded | recorded |
| P5 | `SecureContext` | 3.3.13.   [SecureContext] | recorded | recorded |
| P5 | `Unscopable` | 3.3.14.   [Unscopable] | recorded | recorded |
| P5 | `js-legacy-extended-attributes` | 3.4.     Legacy extended attributes | recorded | recorded |
| P5 | `LegacyFactoryFunction` | 3.4.1.     [LegacyFactoryFunction] | recorded | recorded |
| P5 | `LegacyLenientSetter` | 3.4.2.     [LegacyLenientSetter] | recorded | recorded |
| P5 | `LegacyLenientThis` | 3.4.3.     [LegacyLenientThis] | recorded | recorded |
| P5 | `LegacyNamespace` | 3.4.4.   [LegacyNamespace] | recorded | recorded |
| P5 | `LegacyNoInterfaceObject` | 3.4.5.     [LegacyNoInterfaceObject] | recorded | recorded |
| P5 | `LegacyNullToEmptyString` | 3.4.6.     [LegacyNullToEmptyString] | recorded | recorded |
| P5 | `LegacyOverrideBuiltIns` | 3.4.7.     [LegacyOverrideBuiltIns] | recorded | recorded |
| P5 | `LegacyTreatNonObjectAsNull` | 3.4.8.     [LegacyTreatNonObjectAsNull] | recorded | recorded |
| P5 | `LegacyUnenumerableNamedProperties` | 3.4.9.   [LegacyUnenumerableNamedProperties] | recorded | recorded |
| P5 | `LegacyUnforgeable` | 3.4.10.     [LegacyUnforgeable] | recorded | recorded |
| P5 | `LegacyWindowAlias` | 3.4.11.   [LegacyWindowAlias] | recorded | recorded |
| P5 | `js-security` | 3.5.     Security | recorded | recorded |
| P5 | `js-overloads` | 3.6.     Overload resolution algorithm | recorded | recorded |
| P5 | `js-interfaces` | 3.7.     Interfaces | recorded | recorded |
| P5 | `interface-object` | 3.7.1.       Interface object | recorded | recorded |
| P5 | `legacy-factory-functions` | 3.7.2.     Legacy factory functions | recorded | recorded |
| P5 | `interface-prototype-object` | 3.7.3.   Interface prototype object | recorded | recorded |
| P5 | `named-properties-object` | 3.7.4.   Named properties object | recorded | recorded |
| P5 | `named-properties-object-getownproperty` | 3.7.4.1.   [[GetOwnProperty]] | recorded | recorded |
| P5 | `named-properties-object-defineownproperty` | 3.7.4.2.   [[DefineOwnProperty]] | recorded | recorded |
| P5 | `named-properties-object-delete` | 3.7.4.3.   [[Delete]] | recorded | recorded |
| P5 | `named-properties-object-setprototypeof` | 3.7.4.4.   [[SetPrototypeOf]] | recorded | recorded |
| P5 | `named-properties-object-preventextensions` | 3.7.4.5.   [[PreventExtensions]] | recorded | recorded |
| P5 | `js-constants` | 3.7.5.     Constants | recorded | recorded |
| P5 | `js-attributes` | 3.7.6.     Attributes | recorded | recorded |
| P5 | `js-operations` | 3.7.7.     Operations | recorded | recorded |
| P5 | `js-default-operations` | 3.7.7.1.     Default operations | recorded | recorded |
| P5 | `js-default-tojson` | 3.7.7.1.1.     Default toJSON operation | recorded | recorded |
| P5 | `js-stringifier` | 3.7.8.     Stringifiers | recorded | recorded |
| P5 | `js-iterable` | 3.7.9.     Iterable declarations | recorded | recorded |
| P5 | `js-default-iterator-object` | 3.7.9.1.     Default iterator objects | recorded | recorded |
| P5 | `js-iterator-prototype-object` | 3.7.9.2.     Iterator prototype object | recorded | recorded |
| P5 | `js-asynchronous-iterable` | 3.7.10.     Asynchronous iterable declarations | recorded | recorded |
| P5 | `js-default-asynchronous-iterator-object` | 3.7.10.1.     Default asynchronous iterator objects | recorded | recorded |
| P5 | `js-asynchronous-iterator-prototype-object` | 3.7.10.2.     Asynchronous iterator prototype object | recorded | recorded |
| P5 | `js-maplike` | 3.7.11.     Maplike declarations | recorded | recorded |
| P5 | `js-map-size` | 3.7.11.1.     size | recorded | recorded |
| P5 | `js-map-iterator` | 3.7.11.2.         %Symbol.iterator% | recorded | recorded |
| P5 | `js-map-entries` | 3.7.11.3.     entries | recorded | recorded |
| P5 | `js-map-keys` | 3.7.11.4.       keys | recorded | recorded |
| P5 | `js-map-values` | 3.7.11.5.     values | recorded | recorded |
| P5 | `js-map-forEach` | 3.7.11.6.       forEach | recorded | recorded |
| P5 | `js-map-get` | 3.7.11.7.       get | recorded | recorded |
| P5 | `js-map-has` | 3.7.11.8.     has | recorded | recorded |
| P5 | `js-map-set` | 3.7.11.9.     set | recorded | recorded |
| P5 | `js-map-delete` | 3.7.11.10.     delete | recorded | recorded |
| P5 | `js-map-clear` | 3.7.11.11.     clear | recorded | recorded |
| P5 | `js-setlike` | 3.7.12.     Setlike declarations | recorded | recorded |
| P5 | `js-set-size` | 3.7.12.1.     size | recorded | recorded |
| P5 | `js-set-iterator` | 3.7.12.2.     %Symbol.iterator% | recorded | recorded |
| P5 | `js-set-entries` | 3.7.12.3.       entries | recorded | recorded |
| P5 | `js-set-keys` | 3.7.12.4.     keys | recorded | recorded |
| P5 | `js-set-values` | 3.7.12.5.     values | recorded | recorded |
| P5 | `js-set-forEach` | 3.7.12.6.     forEach | recorded | recorded |
| P5 | `js-set-has` | 3.7.12.7.     has | recorded | recorded |
| P5 | `js-set-add` | 3.7.12.8.       add | recorded | recorded |
| P5 | `js-set-delete` | 3.7.12.9.     delete | recorded | recorded |
| P5 | `js-set-clear` | 3.7.12.10.     clear | recorded | recorded |
| P5 | `js-platform-objects` | 3.8.     Platform objects implementing interfaces | recorded | recorded |
| P5 | `platform-object-setprototypeof` | 3.8.1.     [[SetPrototypeOf]] | recorded | recorded |
| P5 | `js-legacy-platform-objects` | 3.9.       Legacy platform objects | recorded | recorded |
| P5 | `legacy-platform-object-getownproperty` | 3.9.1.     [[GetOwnProperty]] | recorded | recorded |
| P5 | `legacy-platform-object-set` | 3.9.2.     [[Set]] | recorded | recorded |
| P5 | `legacy-platform-object-defineownproperty` | 3.9.3.     [[DefineOwnProperty]] | recorded | recorded |
| P5 | `legacy-platform-object-delete` | 3.9.4.     [[Delete]] | recorded | recorded |
| P5 | `legacy-platform-object-preventextensions` | 3.9.5.     [[PreventExtensions]] | recorded | recorded |
| P5 | `legacy-platform-object-ownpropertykeys` | 3.9.6.       [[OwnPropertyKeys]] | recorded | recorded |
| P5 | `legacy-platform-object-abstract-ops` | 3.9.7.   Abstract operations | recorded | recorded |
| P5 | `js-observable-arrays` | 3.10.     Observable array exotic objects | recorded | recorded |
| P5 | `js-observable-array-defineProperty` | 3.10.1.      defineProperty | recorded | recorded |
| P5 | `js-observable-array-deleteProperty` | 3.10.2.      deleteProperty | recorded | recorded |
| P5 | `js-observable-array-get` | 3.10.3.      get | recorded | recorded |
| P5 | `js-observable-array-getOwnPropertyDescriptor` | 3.10.4.      getOwnPropertyDescriptor | recorded | recorded |
| P5 | `js-observable-array-has` | 3.10.5.      has | recorded | recorded |
| P5 | `js-observable-array-ownKeys` | 3.10.6.      ownKeys | recorded | recorded |
| P5 | `js-observable-array-preventExtensions` | 3.10.7.      preventExtensions | recorded | recorded |
| P5 | `js-observable-array-set` | 3.10.8.      set | recorded | recorded |
| P5 | `js-observable-array-abstract-operations` | 3.10.9.     Abstract operations | recorded | recorded |
| P5 | `js-user-objects` | 3.11.     Callback interfaces | recorded | recorded |
| P5 | `legacy-callback-interface-object` | 3.11.1.   Legacy callback interface object | recorded | recorded |
| P5 | `js-invoking-callback-functions` | 3.12.     Invoking callback functions | recorded | recorded |
| P5 | `js-namespaces` | 3.13.     Namespaces | recorded | recorded |
| P5 | `namespace-object` | 3.13.1.   Namespace object | recorded | recorded |
| P5 | `js-DOMException-specialness` | 3.14.1.           DOMException   custom bindings | recorded | recorded |
| P5 | `js-exception-objects` | 3.14.2.     Exception objects | recorded | recorded |
| P5 | `js-creating-throwing-exceptions` | 3.14.3.     Creating and throwing exceptions | recorded | recorded |
| P5 | `js-handling-exceptions` | 3.14.4.     Handling exceptions | recorded | recorded |
| P2 | `common` | 4.   Common definitions | encoded | `webidl:CommonDefinition` |
| P4 | `ArrayBufferView` | 4.1.     ArrayBufferView | encoded | `webidl:ArrayBufferView` |
| P4 | `BufferSource` | 4.2.     BufferSource | encoded | `webidl:BufferSource` |
| P4 | `AllowSharedBufferSource` | 4.3.   AllowSharedBufferSource | encoded | `webidl:AllowSharedBufferSource` |
| P3 | `idl-DOMException` | 4.4.     DOMException | encoded | `webidl:DOMException` |
| P4 | `Function` | 4.5.     Function | encoded | `webidl:Function` |
| P4 | `VoidFunction` | 4.6.   VoidFunction | encoded | `webidl:VoidFunction` |
| P2 | `extensibility` | 5.   Extensibility | encoded | `webidl:Extensibility` |
| P2 | `legacy-constructs` | 6.   Legacy constructs | recorded | recorded |
| P2 | `referencing` | 7.   Referencing this specification | recorded | recorded |
| P2 | `priv-sec` | 8.   Privacy and Security Considerations | recorded | recorded |
| P2 | `acknowledgements` | Acknowledgments | recorded | recorded |
| P2 | `idl-grammar` | IDL grammar | recorded | recorded |
| P2 | `conventions` | Document conventions | recorded | recorded |
| P2 | `conformance` | Conformance | encoded | `webidl:ConformingImplementation` |
| P2 | `ipr` | Intellectual property rights | recorded | recorded |
| P2 | `index-defined-here` | Terms defined by this specification | recorded | recorded |
| P2 | `index-defined-elsewhere` | Terms defined by reference | recorded | recorded |
| P2 | `normative` | Normative References | recorded | recorded |
| P2 | `informative` | Non-Normative References | recorded | recorded |
| P2 | `idl-index` | IDL Index | recorded | recorded |
