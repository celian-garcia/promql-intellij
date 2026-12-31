package com.celiangarcia.promql

import com.intellij.psi.TokenType
import com.intellij.psi.tree.IElementType

object PromQLTokenTypes {
    val KEYWORD: IElementType = PromQLTokenType("KEYWORD")
    val FUNCTION: IElementType = PromQLTokenType("FUNCTION")
    val IDENTIFIER: IElementType = PromQLTokenType("IDENTIFIER")
    val NUMBER: IElementType = PromQLTokenType("NUMBER")
    val STRING: IElementType = PromQLTokenType("STRING")
    val COMMENT: IElementType = PromQLTokenType("COMMENT")
    val OPERATOR: IElementType = PromQLTokenType("OPERATOR")
    val BRACKET: IElementType = PromQLTokenType("BRACKET")
    val BAD_CHARACTER: IElementType = PromQLTokenType("BAD_CHARACTER")
    val WHITE_SPACE: IElementType = TokenType.WHITE_SPACE

    private val keywords = setOf(
        "and", "by", "bool", "group_left", "group_right", "ignoring", "offset", "on",
        "or", "unless", "without", "anchored", "smoothed"
    )
    private val aggregations = setOf(
        "sum", "min", "max", "avg", "group", "stddev", "stdvar", "count", "count_values",
        "bottomk", "topk", "quantile", "limitk", "limit_ratio"
    )
    private val functions = setOf(
        "abs", "absent", "absent_over_time", "acos", "acosh", "asin", "asinh", "atan",
        "atanh", "ceil", "changes", "clamp", "clamp_max", "clamp_min", "cos", "cosh",
        "day_of_month", "day_of_week", "days_in_month", "delta", "deriv",
        "double_exponential_smoothing", "exp", "floor", "histogram_avg", "histogram_count",
        "histogram_fraction", "histogram_quantile", "histogram_stddev", "histogram_stdvar",
        "histogram_sum", "holt_winters", "hour", "idelta", "increase", "info", "irate",
        "label_join", "label_replace", "ln", "log10", "log2", "max_over_time",
        "min_over_time", "minute", "month", "predict_linear", "quantile_over_time",
        "rate", "resets", "round", "scalar", "sin", "sinh", "sort", "sort_desc", "sqrt",
        "time", "timestamp", "vector", "year"
    )

    fun classifyIdentifier(identifier: String): IElementType {
        return when {
            identifier in functions -> FUNCTION
            identifier in keywords || identifier in aggregations ||
                aggregations.any { identifier == "${it}_over_time" } -> KEYWORD
            else -> IDENTIFIER
        }
    }

    private class PromQLTokenType(debugName: String) : IElementType(debugName, PromQLLanguage)
}
