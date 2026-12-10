# Architecture

## Module registry

Client modules are addressed by stable integer indexes. `ModuleRegistry` is the shared access point for reading and updating module state. The UI and runtime hooks use the same registry so both Minecraft branches follow one toggle contract.

Human-readable labels belong to the language resources. Code constructs translation keys from the module index, so wording changes stay in the resources layer.

## Toggle lifecycle

The client entrypoint loads configuration before registering input handlers. A toggle updates the registry, writes the configuration, and is immediately reflected by runtime hooks and the settings screen.

The Mixin entrypoint remains version-specific. Its anchor and injection requirement are unchanged.

## Configuration contract

The runtime configuration file remains `q.json`. Older one-letter records (`a` through `h`) are accepted. New writes use the indexed module section:

```text
[modules]
module.0:false
module.1:true
```

The index range is defined by `ModuleRegistry.COUNT`. Unknown indexes are ignored, which keeps the file forward-compatible.
