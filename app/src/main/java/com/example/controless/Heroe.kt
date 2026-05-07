package com.example.controless

import android.os.Parcel
import android.os.Parcelable
import kotlinx.parcelize.Parcelize


@Parcelize

class Heroe(val nombre: String, val nivel: Int) : Parcelable {

    fun describeContents(): Int

    fun writeToParcel(dest: Parcel, flags: Int)
}



    /*{
        dest.writeString(nombre)
        dest.writeInt(nivel)
    }

    companion object CREATOR : Parcelable.Creator<Heroe> {
        override fun createFromParcel(parcel: Parcel): Heroe = Heroe(
            nombre = parcel.readString() ?: "",
            nivel = parcel.readInt()
        )

        override fun newArray(size: Int): Array<Heroe?> = arrayOfNulls(size)

    }
}
        */

