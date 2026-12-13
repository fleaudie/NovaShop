package com.fleaudie.novashop.feature.home

data class PreviewProduct(val name:String,val price:String,val category:String,val image:String)
internal val previewProducts=listOf(
 PreviewProduct("Everyday blue bag","$89.00","Style","womens-bags/blue-women's-handbag"),
 PreviewProduct("Beats Flex earphones","$129.00","Tech","mobile-accessories/beats-flex-wireless-earphones"),
 PreviewProduct("Ceramic essentials","$32.00","Home","kitchen-accessories/plate"),
 PreviewProduct("Daily fragrance","$64.00","Beauty","fragrances/dior-j'adore")
)
internal fun photo(path:String)="https://cdn.dummyjson.com/product-images/$path/1.webp"

