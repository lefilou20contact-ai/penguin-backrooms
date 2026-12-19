# Horizon edition

This folder builds a Horizon content mod (`.hmod`) for Minecraft 26.3. It is separate from the Fabric JAR.

## Included in this first port
- Six decorative store/Backrooms blocks, plus a non-functional portal frame.
- The Backrooms ticket and penguin egg as decorative items.
- Custom block/item models, textures and French/English names.

## Known limitations
Horizon does not execute Fabric Java code. This content package therefore does not include the Java-generated store, the custom dimension/maze feature, the penguin entity or its AI, the scare events, or the PC/phone bridge. The portal frame is decorative in this edition and does not teleport.
The Horizon code-mod API will be developed separately; the eventual code portion should use its WebAssembly route where possible, rather than asking players to trust unrestricted native code.

## Build
GitHub Actions runs `cargo horizon-mod build` and `cargo horizon-mod check`, then uploads the `.hmod` artifact.
