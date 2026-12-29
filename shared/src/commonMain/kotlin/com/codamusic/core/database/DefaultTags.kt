package com.codamusic.core.database

import com.codamusic.core.domain.models.LibraryTag

object DefaultTags {
    const val ID_WARMUP = "d84961bd-f485-42f3-b93a-39cced6695e0"
    const val ID_STUDY = "14975520-d99b-42e4-8483-1e61deaa3708"
    const val ID_ETUDE = "b9a27bf8-ed9e-4bad-83dd-d522f2e99ac8"
    const val ID_REPERTOIRE = "cf1f7ea6-e245-4c03-ac52-f46fcdc9816e"
    const val ID_EXCERPT = "f9e71ea4-8bbd-4bea-8c6a-9463ee07b701"

    val ALL = listOf(
        LibraryTag(id = ID_WARMUP, name = "Warmup", colorKey = 5, order = 4, isCustom = false),
        LibraryTag(id = ID_STUDY, name = "Study", colorKey = 6, order = 2, isCustom = false),
        LibraryTag(id = ID_EXCERPT, name = "Excerpt", colorKey = 7, order = 3, isCustom = false),
        LibraryTag(id = ID_REPERTOIRE, name = "Repertoire", colorKey = 8, order = 0, isCustom = false),
        LibraryTag(id = ID_ETUDE, name = "Etude", colorKey = 11, order = 1, isCustom = false)
    )
}
