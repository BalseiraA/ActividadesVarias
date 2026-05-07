package com.example.actividadesvarias

import android.os.Parcelable
import kotlinx.android.parcel.Parcelize

@Parcelize
class Heroe(val nombre: String, val nivel: Int, val vida: Int) : Parcelable
/*class Heroe(val nombre: String, val nivel: Int, val vida: Int) : Parcelable {
    override fun describeContents(): Int = 0
    override fun writeToParcel(dest: Parcel, flags: Int) {
        dest.writeString(nombre)
        dest.writeInt(nivel)
        dest.writeInt(vida)
    }
    companion object CREATOR : Parcelable.Creator<Heroe>{
        override fun createFromParcel(parcel: Parcel): Heroe = Heroe(
            parcel.readString() ?: "",
            parcel.readInt(),
            parcel.readInt()
        )

        override fun newArray(size: Int): Array<Heroe?> = arrayOfNulls(size)

    }
}*/