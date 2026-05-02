package com.example.aplicacionrecetas.viewmodel

import androidx.lifecycle.ViewModel
import com.example.aplicacionrecetas.model.Receta

class RecetasViewModel : ViewModel(){

    val recetas: List<Receta> = listOf(
        Receta(
            id = 1,
            nombre = "Bizcocho de castañas",
            categoria = "Desayuno",
            urlFoto = "",
            ingredientes = listOf(
                "6 huevos",
                "250 g de castañas",
                "75 g de mantequilla a temperatura ambiente",
                "250 g de azúcar",
                "150 g de maicena",
                "1/2 l de leche",
                "1 pizca de sal",
                "1 cucharada de levadura química"
            ),
            pasos = listOf(
                "Ponemos un cazo con agua a hervir. Cuando comience a hervir echamos las castañas y las retiramos a los 10 segundos.",
                "Pelamos las castañas y las cocemos en la leche con una pizca de sal durante 30 min. Trituramos las castañas con la leche y reservamos.",
                "Batimos los huevos añadiendo uno a uno. Añadimos el azúcar y seguimos batiendo hasta que la mezcla quede espumosa.",
                "Unimos la crema de castañas, la maicena, la mantequilla y la levadura con los huevos y el azúcar. Revolvemos bien y vertemos en un molde engrasado.",
                "Horneamos con el horno precalentado durante 45 minutos a 170ºC.",
                "Retiramos del horno cuando al pincharlo con un cuchillo éste salga limpio. Dejamos enfriar en una rejilla."
            )
        ),

        Receta(
            id = 2,
            nombre = "Magdalenas de chocolate",
            categoria = "Desayuno",
            urlFoto = "",
            ingredientes = listOf(
                "3 huevos M",
                "230 g de harina de repostería",
                "150 g de azúcar moreno",
                "50 ml de leche",
                "100 ml de aceite de oliva",
                "10 g de levadura química",
                "Zumo de 1/2 naranja",
                "1 pizca de sal",
                "1 cucharadita de canela",
                "2 cucharadas de sésamo tostado",
                "2 cucharadas de cacao puro en polvo"
            ),
            pasos = listOf(
                "Tamizamos la harina y la mezclamos con la sal, la canela, el sésamo y la levadura.",
                "Batimos los huevos con el azúcar durante 15 minutos hasta obtener una pasta homogénea.",
                "Mezclamos la leche con el aceite y vertemos poco a poco sobre los huevos mientras batimos.",
                "Incorporamos la mezcla de harina y el zumo de naranja.",
                "Tapamos con film y reservamos en la nevera durante 1 hora.",
                "Precalentamos el horno a 250ºC.",
                "Repartimos la masa en cápsulas de papel hasta la mitad de su capacidad.",
                "Metemos en el horno, esperamos 1 minuto y bajamos a 200ºC durante 12 minutos."
            )
        ),

        Receta(
            id = 3,
            nombre = "Crema de nécoras",
            categoria = "Comida",
            urlFoto = "",
            ingredientes = listOf(
                "4 nécoras grandes crudas",
                "1 cebolla",
                "1 zanahoria",
                "1 copa de brandy",
                "1 vasito de vino blanco",
                "90 g de arroz",
                "1 cola de rape (aprox 300g)",
                "1 diente de ajo",
                "1 pimiento verde",
                "3 cucharadas de salsa de tomate",
                "1/2 pimiento rojo",
                "Sal y pimienta",
                "1 cucharadita de pimentón dulce",
                "Aceite de oliva",
                "1 puerro",
                "2.5 litros de agua",
                "1 hoja de laurel"
            ),
            pasos = listOf(
                "Preparamos el caldo: ponemos la cabeza de rape en una olla con 2.5 litros de agua, 1 puerro, 1 cebolla, 1 ajo, 1 hoja de laurel, sal y pimienta. Cocemos 30 min y reservamos.",
                "Hacemos un sofrito con la cebolla, la zanahoria y los pimientos en aceite de oliva. Añadimos el vino y el brandy y reducimos 1 minuto.",
                "Lavamos las nécoras, las machacamos y las añadimos al sofrito con cáscara.",
                "Añadimos el tomate y dejamos 1 minuto.",
                "Vertemos el caldo, el arroz y el rape en trozos. Cocemos lentamente 1 hora sin tapa.",
                "Batimos la crema con las cáscaras y la colamos con un chino.",
                "Volvemos a poner la mezcla colada a fuego.",
                "Freímos 1 ajo con pimentón, añadimos caldo, disolvemos y vertemos a la olla.",
                "Salpimentamos y cocemos 20 minutos más para que espese.",
                "Decoramos con unas gotas de nata formando espirales en la superficie."
            )
        ),

        Receta(
            id = 4,
            nombre = "Patatas rellenas de carrilleras",
            categoria = "Comida",
            urlFoto = "",
            ingredientes = listOf(
                "12 patatas medianas",
                "3 carrilleras de ternera grandes",
                "2 cebollas",
                "1 puerro",
                "2 zanahorias",
                "2 dientes de ajo",
                "4 boletus",
                "1 botella de vino",
                "1 chorro de brandy",
                "1 litro de caldo de pollo",
                "1 huevo",
                "1 hoja de laurel",
                "Aceite de oliva",
                "Sal y pimienta",
                "Harina de trigo"
            ),
            pasos = listOf(
                "Pedimos al carnicero que quite los nervios y la piel de las carrilleras.",
                "Metemos las carrilleras en agua muy fría con hielo durante 30 minutos.",
                "Cortamos las cebollas, el puerro, las zanahorias y el ajo muy fino y reservamos.",
                "Escurrimos las carrilleras, las secamos y las espolvoreamos de harina.",
                "Freímos las carrilleras a fuego fuerte para dorarlas. Salpimentamos y reservamos.",
                "En una olla doramos la verdura, añadimos las carrilleras y dejamos 5 minutos.",
                "Añadimos el brandy, el vino y dejamos hervir 30 minutos sin tapa.",
                "Agregamos el caldo, el laurel y cocemos a fuego lento 2 horas.",
                "Deshacemos las carrilleras con los dedos y colamos la salsa.",
                "Pelamos y vaciamos las patatas. Las rellenamos con la carne y las cerramos.",
                "Enharinamos y pasamos por huevo la apertura. Freímos con la apertura hacia abajo para sellar.",
                "Cocemos las patatas en la salsa a fuego lento hasta que estén tiernas.",
                "Salteamos los boletus en aceite con un chorro de brandy y salpimentamos.",
                "Servimos las patatas sobre un lecho de boletus regadas con su salsa."
            )
        ),

        Receta(
            id = 5,
            nombre = "Arroz con leche",
            categoria = "Postre",
            urlFoto = "",
            ingredientes = listOf(
                "1 litro de leche entera",
                "100 g de arroz bomba",
                "200 ml de agua",
                "1 cucharada de mantequilla",
                "1 cucharada de anís",
                "6 cucharadas de azúcar blanco",
                "1 pizca de sal",
                "La corteza de 1/2 limón",
                "1 rama de canela",
                "Azúcar para quemar"
            ),
            pasos = listOf(
                "Ponemos la leche con la canela, la corteza de limón y una pizca de sal. Dejamos hervir 15 minutos y reservamos.",
                "Lavamos el arroz y lo ponemos en una olla con agua que lo cubra. Dejamos hervir hasta que se consuma el líquido.",
                "Echamos la mitad de la leche y vamos añadiendo el resto poco a poco durante 45-50 minutos de cocción lenta.",
                "Cuando la leche casi se haya consumido echamos el azúcar, la mantequilla y el anís. Revolvemos 2 minutos y repartimos en recipientes.",
                "Al servir echamos azúcar por encima y quemamos con un soplete."
            )
        ),

        Receta(
            id = 6,
            nombre = "Pasteles de tarta de queso",
            categoria = "Postre",
            urlFoto = "",
            ingredientes = listOf(
                "250 g de queso cremoso tipo Philadelphia",
                "100 g de azúcar",
                "3 huevos",
                "1 cucharadita de azúcar avainillado",
                "100 ml de nata de montar",
                "1 pizca de sal",
                "20 g de mantequilla",
                "Chocolate para fundir"
            ),
            pasos = listOf(
                "Mezclamos todos los ingredientes hasta que estén bien integrados.",
                "Vertemos la masa en moldes individuales untados con mantequilla.",
                "Horneamos a 170ºC durante 30 minutos con el horno precalentado.",
                "Sacamos del horno, dejamos enfriar e introducimos en el congelador 30 minutos.",
                "Derretimos el chocolate al baño María.",
                "Sacamos de los moldes y echamos una capa de chocolate caliente por encima.",
                "Adornamos con frambuesas, bolitas de chocolate o frutos secos."
            )
        ),

        Receta(
            id = 7,
            nombre = "Buñuelos de calabaza",
            categoria = "Masas",
            urlFoto = "",
            ingredientes = listOf(
                "400 g de calabaza sin piel",
                "200 g de harina",
                "15 g de levadura de panadería fresca",
                "1 cucharadita de sal",
                "1 estrella de anís",
                "2 clavos de olor",
                "5 vainas de cardamomo",
                "100 g de chocolate de repostería",
                "2 cucharadas de maicena",
                "1/2 litro de leche entera",
                "3 yemas de huevo",
                "4 cucharadas de azúcar",
                "1 cucharadita de canela",
                "Aceite de girasol para freír"
            ),
            pasos = listOf(
                "Cocemos los trozos de calabaza con agua, las especias y sal hasta que esté tierna.",
                "Escurrimos y dejamos enfriar la calabaza.",
                "Trituramos la calabaza y añadimos la harina y la levadura. Dejamos levar 1 hora.",
                "Batimos las yemas con el azúcar.",
                "Fundimos el chocolate a fuego mínimo.",
                "Mezclamos la leche con la maicena y la canela. Incorporamos al huevo y el azúcar.",
                "Vertemos la mezcla en el chocolate y revolvemos sin parar hasta que hierva 5 minutos. Dejamos enfriar.",
                "Cogemos cucharadas de masa y las freímos en aceite de girasol muy caliente.",
                "Dejamos los buñuelos en papel absorbente.",
                "Rellenamos cada buñuelo con la crema de chocolate usando una manga pastelera."
            )
        ),

        Receta(
            id = 8,
            nombre = "Bartolos de almendra",
            categoria = "Masas",
            urlFoto = "",
            ingredientes = listOf(
                "1 lámina de hojaldre",
                "Mantequilla para untar",
                "200 g de almendras molidas sin tostar",
                "250 g de azúcar",
                "2 cucharadas de agua",
                "3 yemas de huevo",
                "2 cucharadas de brandy",
                "1 tacita de agua para el glaseado",
                "2 tacitas de azúcar para el glaseado",
                "1 chorro de limón"
            ),
            pasos = listOf(
                "Cocemos el azúcar con el agua hasta conseguir un almíbar cristalino.",
                "Retiramos del fuego y añadimos la almendra, el brandy y las yemas. Revolvemos bien.",
                "Pintamos los moldes con mantequilla.",
                "Forramos los moldes con el hojaldre cortándolo con el borde del molde.",
                "Rellenamos cada molde con la masa de almendra.",
                "Hacemos tiras con los recortes del hojaldre y las ponemos sobre la almendra.",
                "Horneamos con el horno precalentado hasta que se doren.",
                "Sacamos del horno, esperamos 10 minutos y desmoldamos. Dejamos enfriar.",
                "Cocemos el agua con el azúcar del glaseado hasta formar un almíbar espeso. Añadimos el limón.",
                "Cubrimos los bartolos con el glaseado para darles brillo."
            )
        )
    )


    fun obtenerRecetaPorId(id:  Int): Receta? = recetas.find { it.id == id }

    fun filtrarRecetas(nombre: String, categoria: String): List<Receta>{
        return recetas.filter { receta ->
            (nombre.isEmpty() || receta.nombre.contains(nombre, ignoreCase = true)) &&
            (categoria == "Todas" || receta.categoria == categoria)
        }
    }

}