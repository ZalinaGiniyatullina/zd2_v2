package com.example.zd2_v2_giniyatullina.network

import android.content.Context
import android.net.Uri
import com.android.volley.Request
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import com.example.zd2_v2_giniyatullina.R
import org.json.JSONObject
import kotlin.math.roundToInt

//Работа с API
//По названию блюда возвращает калории и БЖУ

object SpoonacularApi {

    private const val API_KEY = "1f506dad21054b63a92fd38b7699c199"

    private const val BASE_URL = "https://api.spoonacular.com/recipes/guessNutrition"

    fun loadNutrition(
        context: Context,
        title: String,
        onResult: (calories: String, nutrients: String) -> Unit,
        onError: (String) -> Unit
    ) {
        if (API_KEY.isBlank()) {
            onError(context.getString(R.string.api_need_key))
            return
        }

        val url = "$BASE_URL?title=${Uri.encode(title)}&apiKey=$API_KEY"

        val request = StringRequest(
            Request.Method.GET,
            url,
            { response ->
                try {
                    val json = JSONObject(response)
                    val calories = json.getJSONObject("calories").getDouble("value").roundToInt()
                    val protein = json.getJSONObject("protein").getDouble("value").roundToInt()
                    val fat = json.getJSONObject("fat").getDouble("value").roundToInt()
                    val carbs = json.getJSONObject("carbs").getDouble("value").roundToInt()

                    onResult(
                        calories.toString(),
                        context.getString(R.string.nutrients_format, protein, fat, carbs)
                    )
                } catch (e: Exception) {
                    onError(context.getString(R.string.api_error))
                }
            },
            { onError(context.getString(R.string.api_error)) }
        )

        Volley.newRequestQueue(context.applicationContext).add(request)
    }
}
