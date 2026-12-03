# Steez Client
Fabric 1.21.11 kliens mod.

## Jar készítése GitHubon
1. Hozz létre egy új repót, és töltsd fel ide ennek a mappának a tartalmát.
2. Actions fül -> "Build Steez Client" (push után magától fut) -> kattints a futásra.
3. Lent az Artifacts résznél töltsd le a `steez-client` zipet, benne van a jar.
4. A jar mehet a .minecraft/mods mappába (Fabric Loader + Fabric API kell mellé).

Kiadás: `git tag v0.1.0 && git push --tags` -> a jar a Releases oldalra is felkerül.
