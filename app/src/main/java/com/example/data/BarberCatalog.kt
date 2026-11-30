package com.example.data

import androidx.annotation.DrawableRes
import com.example.R

data class BarberService(
  val id: String,
  val name: String,
  val description: String,
  val priceLabel: String,
  val category: ServiceCategory,
)

enum class ServiceCategory(val label: String) {
  CABELO("Cabelo"),
  BARBA_ROSTO("Barba & Rosto"),
  QUIMICA_ESTILO("Estilo & Química"),
}

data class BarberProduct(
  val id: String,
  val title: String,
  val subtitle: String,
  val packagingHighlights: List<String>,
  val volumeLabel: String,
  @DrawableRes val imageRes: Int,
)

enum class GalleryCategory(val label: String) {
  ALL("Todos"),
  HAIRCUTS("Cortes & Degradês"),
  TOOLS_SHOP("Barbearia & Ofício"),
  BRAND("Identidade"),
}

data class GalleryPhoto(
  val id: String,
  val title: String,
  val caption: String,
  val category: GalleryCategory,
  @DrawableRes val imageRes: Int,
)

object BarberCatalog {

  val services: List<BarberService> = listOf(
    BarberService(
      id = "corte",
      name = "Corte",
      description = "Corte clássico ou degradê com acabamento alinhado.",
      priceLabel = "R$ 30",
      category = ServiceCategory.CABELO,
    ),
    BarberService(
      id = "corte_tesoura",
      name = "Corte na tesoura",
      description = "Execução artesanal totalmente na tesoura para caimento natural.",
      priceLabel = "R$ 40",
      category = ServiceCategory.CABELO,
    ),
    BarberService(
      id = "cabelo_barba",
      name = "Cabelo e barba",
      description = "Combo completo tradicional: corte alinhado e barba desenhada.",
      priceLabel = "R$ 50",
      category = ServiceCategory.CABELO,
    ),
    BarberService(
      id = "pezinho",
      name = "Pezinho",
      description = "Acabamento preciso nos contornos e nuca.",
      priceLabel = "R$ 5",
      category = ServiceCategory.CABELO,
    ),
    BarberService(
      id = "barba",
      name = "Barba",
      description = "Modelagem, alinhamento e cuidado clássico para a barba.",
      priceLabel = "R$ 20",
      category = ServiceCategory.BARBA_ROSTO,
    ),
    BarberService(
      id = "sobrancelha_gilete",
      name = "Sobrancelha na gilete",
      description = "Design e limpeza rápida com lâmina de precisão.",
      priceLabel = "R$ 10",
      category = ServiceCategory.BARBA_ROSTO,
    ),
    BarberService(
      id = "sobrancelha_pinca",
      name = "Sobrancelha na pinça",
      description = "Modelagem detalhada fio a fio na pinça.",
      priceLabel = "R$ 15",
      category = ServiceCategory.BARBA_ROSTO,
    ),
    BarberService(
      id = "limpeza_facial",
      name = "Limpeza facial",
      description = "Higienização e cuidado revitalizante para a pele do rosto.",
      priceLabel = "R$ 30",
      category = ServiceCategory.BARBA_ROSTO,
    ),
    BarberService(
      id = "platinado",
      name = "Platinado",
      description = "Descoloração global com tom platinado uniforme.",
      priceLabel = "R$ 100",
      category = ServiceCategory.QUIMICA_ESTILO,
    ),
    BarberService(
      id = "botox",
      name = "Botox",
      description = "Tratamento capilar de alinhamento e redução de volume.",
      priceLabel = "R$ 100",
      category = ServiceCategory.QUIMICA_ESTILO,
    ),
    BarberService(
      id = "luzes_amareladas",
      name = "Luzes amareladas",
      description = "Mechas iluminadas com contraste dourado clássico.",
      priceLabel = "R$ 30",
      category = ServiceCategory.QUIMICA_ESTILO,
    ),
    BarberService(
      id = "luzes_platinadas",
      name = "Luzes platinadas",
      description = "Mechas selecionadas em tom platinado frio.",
      priceLabel = "R$ 50",
      category = ServiceCategory.QUIMICA_ESTILO,
    ),
    BarberService(
      id = "free_styler",
      name = "Free Styler",
      description = "Desenho artístico e riscos personalizados no corte.",
      priceLabel = "R$ 10",
      category = ServiceCategory.QUIMICA_ESTILO,
    ),
  )

  val products: List<BarberProduct> = listOf(
    BarberProduct(
      id = "don_pelo_minoxidil",
      title = "Don Pelo – Shampoo 3 em 1 com Minoxidil",
      subtitle = "Embalagem roxa • Linha masculina",
      packagingHighlights = listOf(
        "Shampoo com Minoxidil (3 em 1)",
        "Indicação na embalagem: Cresce • Fortalece • Hidrata",
        "Identidade original Don Pelo",
      ),
      volumeLabel = "250 ml",
      imageRes = R.drawable.photo_product_don_pelo_minoxidil,
    ),
    BarberProduct(
      id = "don_pelo_escurecedor",
      title = "Don Pelo – Shampoo 3 em 1",
      subtitle = "Shampoo + condicionador + escurecedor",
      packagingHighlights = listOf(
        "Embalagem preta com detalhes dourados",
        "Higieniza, condiciona e reduz os fios brancos gradualmente",
        "Indicação na embalagem: Ação em 5 minutos",
      ),
      volumeLabel = "250 ml",
      imageRes = R.drawable.photo_product_don_pelo_escurecedor,
    ),
  )

  val galleryPhotos: List<GalleryPhoto> = listOf(
    GalleryPhoto(
      id = "fade_after",
      title = "Degradê & Acabamento Limpo",
      caption = "Transição suave nas laterais e contorno frontal definido.",
      category = GalleryCategory.HAIRCUTS,
      imageRes = R.drawable.photo_cut_fade,
    ),
    GalleryPhoto(
      id = "williton_portrait",
      title = "Williton Martins",
      caption = "À frente da Barber Shop Central no Cabo de Santo Agostinho, PE.",
      category = GalleryCategory.TOOLS_SHOP,
      imageRes = R.drawable.photo_williton,
    ),
    GalleryPhoto(
      id = "barber_tools",
      title = "Navalha, Tesoura & Avental",
      caption = "Precisão manual com ferramentas clássicas de barbearia.",
      category = GalleryCategory.TOOLS_SHOP,
      imageRes = R.drawable.photo_barber_tools,
    ),
    GalleryPhoto(
      id = "kids_cut",
      title = "Corte Clássico Infantil",
      caption = "Topete alinhado e atendimento paciente para todas as idades.",
      category = GalleryCategory.HAIRCUTS,
      imageRes = R.drawable.photo_cut_kids,
    ),
    GalleryPhoto(
      id = "before_shop",
      title = "Preparação & Ambiente Interno",
      caption = "Espaço acolhedor com cadeira clássica e sofá temático.",
      category = GalleryCategory.HAIRCUTS,
      imageRes = R.drawable.photo_cut_before,
    ),
    GalleryPhoto(
      id = "brand_poles",
      title = "Tradição Old School",
      caption = "Postes de barbeiro clássicos e selo da casa.",
      category = GalleryCategory.BRAND,
      imageRes = R.drawable.photo_logo_poles,
    ),
    GalleryPhoto(
      id = "brand_crest",
      title = "Selo Barber Shop Central",
      caption = "Identidade oficial sobre parede de tijolos e madeira.",
      category = GalleryCategory.BRAND,
      imageRes = R.drawable.photo_logo_crest,
    ),
  )
}
