# Como Gerar o Logo PNG do ChefNow

## Método 1: Android Studio (Recomendado) 🎯

1. Abre o projeto **Chefnow** no Android Studio
2. Navega para: `app/src/main/res/drawable/ic_launcher_foreground.xml`
3. Clica com o botão direito no ficheiro → **Open in Preview**
4. No preview, clica no ícone de **Export** (ou menu → Export)
5. Escolhe:
   - **Formato**: PNG
   - **Tamanho**: 512x512 ou 1024x1024 (para alta qualidade)
   - **Nome**: `chefnow_logo.png`
6. Guarda na raiz do projeto

## Método 2: Ferramenta Online 🌐

1. Abre o ficheiro `ic_launcher_foreground.xml` num editor de texto
2. Copia o conteúdo XML
3. Vai a: https://convertio.co/xml-png/ ou https://cloudconvert.com/xml-to-png
4. Cola o XML ou faz upload do ficheiro
5. Converte para PNG (512x512 ou maior)
6. Descarrega e guarda como `chefnow_logo.png` na raiz do projeto

## Método 3: Usando Android Asset Studio (Online) 🎨

1. Vai a: https://romannurik.github.io/AndroidAssetStudio/icons-launcher.html
2. Faz upload do ficheiro `ic_launcher_foreground.xml`
3. Ajusta as configurações se necessário
4. Descarrega o zip
5. Extrai o PNG e renomeia para `chefnow_logo.png`

## Método 4: Script Python (Se tiveres Python instalado) 🐍

```python
# Instalar: pip install cairosvg pillow
import cairosvg
from PIL import Image
import io

# Converter SVG/XML para PNG
cairosvg.svg2png(
    url='app/src/main/res/drawable/ic_launcher_foreground.xml',
    write_to='chefnow_logo.png',
    output_width=512,
    output_height=512
)
```

---

**Nota**: O ficheiro XML vectorial pode precisar de pequenos ajustes para converter corretamente. O Android Studio é o método mais fiável.

