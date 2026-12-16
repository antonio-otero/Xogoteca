# Xogoteca

Colección de videoxogos: a app que fai o grupo de **PMDM · 2º DAM** (IES San Clemente,
curso 2026/2027) no peche de Android. Kotlin con vistas XML, ViewBinding,
Navigation con Safe Args, RecyclerView, ViewModel, LiveData e Room.

Cada fase da app é un **tag** do repositorio. O código leva comentarios que
explican cada peza no momento en que aparece.

## As fases

| Tag | Unidade | Que se engade |
|---|---|---|
| `ud04-1-partida` | UD04 | Punto de partida: grafo, barra de arriba e contedor xa montados; tres pantallas |
| `ud04-2-barra-inferior` | UD04 | Barra inferior (BottomNavigationView) e AppBarConfiguration |
| `ud04-3-menu` | UD04 | Menú da barra de arriba cun MenuProvider (Ordenar, Baleirar) |
| `ud04-4-fab-snackbar` | UD04 | Botón flotante que abre o formulario e avisos con Snackbar |
| `ud04-5-formulario` | UD04 | Formulario con TextInputLayout, Spinner, MaterialSwitch e validación |
| `ud05-1-modelo-lista` | UD05 | Modelo (Xogo, MeusXogos) e lista con RecyclerView |
| `ud05-2-tarxeta-clic` | UD05 | Fila nunha MaterialCardView e pulsar unha fila |
| `ud05-3-ficha` | UD05 | Ficha do xogo con Safe Args (idXogo) |
| `ud05-4-viewmodel` | UD05 | ViewModel compartido: o formulario xa engade |
| `ud05-5-livedata` | UD05 | LiveData: contador, filtro «Sen rematar» e Pendentes **← estás aquí** |
| `ud06-1-gradle-room` | UD06 | Gradle de Room e KSP (a app aínda funciona igual) |
| `ud06-2-room` | UD06 | Room: entidade, DAO e base de datos; os datos quedan |
| `ud06-3-borrar` | UD06 | Borrar desde a ficha e Desfacer |
| `ud06-4-pendentes-sql` | UD06 | Pendentes con SQL: WHERE e COALESCE(SUM) |
| `ud06-5-editar` | UD06 | Editar un xogo co mesmo formulario (@Update) · entrega final |
| `extra-caratulas` | Extra | Carátulas descargadas por URL con Coil (non entra no exame) |

## Neste punto

Chega **`LiveData`**: o `ViewModel` avisa e as pantallas redebúxanse soas. *Ordenar* e *Baleirar* xa se ven ao momento.

- `_xogos` (`MutableLiveData`, privada) e `xogos` (`LiveData`, pública).
- A colección observa con `observe(viewLifecycleOwner)`; o adaptador recibe a lista con `actualizar()`.
- Contador co plural `conta_xogos`, chip de filtro «Sen rematar» e texto de baleiro, todo na función `amosar`.
- *Pendentes* observa o mesmo `LiveData` e resume con `count` e `sumOf`.

Así remata a UD05. Pero se pechas a app do todo, pérdese o que engadiches.
Seguinte paso (UD06): Room.

## Como abrir unha fase

Desde Android Studio: *File › New › Project from Version Control*, co enderezo
do repositorio, e despois cambia ao tag que queiras.

Desde a terminal:

```
git clone https://github.com/antonio-otero/Xogoteca.git
cd Xogoteca
git checkout ud05-3-ficha        # o tag que queiras
```

Para ver **que cambiou** dunha fase á seguinte:

```
git diff ud05-3-ficha ud05-4-viewmodel
```

Ou en GitHub: *Compare* entre os dous tags.

Despois de cambiar de tag: *Sync* de Gradle e **Build › Assemble Project**.
Se a app xa estaba instalada e cambiou a táboa de Room (fases `ud06-…` e
`extra-caratulas`), desinstálaa antes de executala.

## Versións

AGP 9.2.1 · Gradle 9.4.1 · Navigation e Safe Args 2.10.2 · compileSdk 37 ·
minSdk 24. Valen para Android Studio Panda 4, o dos equipos da aula.
