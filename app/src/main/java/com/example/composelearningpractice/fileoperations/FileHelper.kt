package com.example.composelearningpractice.fileoperations

import android.content.Context
import androidx.compose.runtime.snapshots.SnapshotStateList
import java.io.FileNotFoundException
import java.io.ObjectInputStream
import java.io.ObjectOutputStream


const val FILE_NAME = "todolist.txt"

fun writeData(
    context: Context,
    data: SnapshotStateList<String> // defines type of data we are expecting to write to file
) {
    // Open a file output stream to write data to the file
    val fileOutputStream = context.openFileOutput(FILE_NAME, Context.MODE_PRIVATE)
    // Create an ObjectOutputStream to write data to the file
    val objectOutputStream = ObjectOutputStream(fileOutputStream)

    // Create an Array list to store the data
    val itemList = ArrayList<String>()
    // Add/convert the snapshot state list data to the Array list
    itemList.addAll(data)

    // Write the data to the file
    objectOutputStream.writeObject(itemList)
    // Close the file output stream
    objectOutputStream.close()

//    val dataString = data.joinToString("\n")
//    fileOutputStream.write(dataString.toByteArray())
//    fileOutputStream.close()
}

fun readData(context: Context): SnapshotStateList<String> {
    var itemList: ArrayList<String>? = null
    try {
        // Open a file input stream to read data from the file
        val fileInputStream = context.openFileInput(FILE_NAME)
        // Create an ObjectInputStream to read data from the file
        val objectInputStream = ObjectInputStream(fileInputStream)

        // Read the data from the file and convert to an Array list
        itemList = objectInputStream.readObject() as? ArrayList<String>

        // Close the file input stream
        objectInputStream.close()
    } catch (e: FileNotFoundException) {
        // Handle the case where the file doesn't exist
        e.printStackTrace()
    }

    // Create a SnapshotStateList to store the data
    val items = SnapshotStateList<String>()
    // Add the data to the Array list, if Array empty, create empty Snapshot list
    items.addAll(itemList ?: ArrayList())

    return items
}