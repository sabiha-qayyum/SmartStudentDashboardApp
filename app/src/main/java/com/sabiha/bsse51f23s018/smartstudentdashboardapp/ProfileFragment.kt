package com.sabiha.bsse51f23s018.smartstudentdashboardapp

import android.app.Activity
import android.content.Intent
import android.content.SharedPreferences
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment

class ProfileFragment : Fragment() {

    private lateinit var profileImage: ImageView
    private lateinit var btnPickImage: Button
    private lateinit var tvName: TextView
    private lateinit var tvRollNo: TextView
    private lateinit var btnEdit: Button
    private lateinit var progressBar: ProgressBar
    private lateinit var sharedPreferences: SharedPreferences
    private lateinit var imagePickerLauncher: ActivityResultLauncher<Intent>


    private val pickImage = 100
    private var imageUri: Uri? = null

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_profile, container, false)

        // 🔷 Initialize UI components
        profileImage = view.findViewById(R.id.profileImage)
        btnPickImage = view.findViewById(R.id.btnPickImage)
        tvName = view.findViewById(R.id.tvName)
        tvRollNo = view.findViewById(R.id.tvRollNo)
        btnEdit = view.findViewById(R.id.btnEdit)
        progressBar = view.findViewById(R.id.progressBar)

        // 🔷 Load SharedPreferences
        sharedPreferences =
            requireActivity().getSharedPreferences("Mypref", AppCompatActivity.MODE_PRIVATE)
        val name = sharedPreferences.getString("name", "Student")
        val rollno = sharedPreferences.getString("rollno", "BSSE")

        // 🔷 Display stored values
        tvName.text = name
        tvRollNo.text = "Roll No: $rollno"

        // 🔷 Pick image from gallery
//        btnPickImage.setOnClickListener {
//            val gallery = Intent(Intent.ACTION_PICK, MediaStore.Images.Media.INTERNAL_CONTENT_URI)
//            startActivityForResult(gallery, pickImage)
//        }
        imagePickerLauncher =
            registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
                if (result.resultCode == Activity.RESULT_OK) {
                    imageUri = result.data?.data
                    profileImage.setImageURI(imageUri)
                }
            }

        btnPickImage.setOnClickListener {
            val gallery = Intent(Intent.ACTION_PICK, MediaStore.Images.Media.INTERNAL_CONTENT_URI)
            imagePickerLauncher.launch(gallery)
        }


        // 🔷 Show edit dialog
        btnEdit.setOnClickListener {
            showEditDialog()
        }

        return view
    }

    // 🔷 Show AlertDialog for editing profile
    private fun showEditDialog() {
        val dialogView =
            LayoutInflater.from(requireContext()).inflate(R.layout.dialogue_edit_profile, null)
        val etName = dialogView.findViewById<EditText>(R.id.etName)
        val etRoll = dialogView.findViewById<EditText>(R.id.etRoll)

        etName.setText(tvName.text)
        etRoll.setText(tvRollNo.text?.toString()?.replace("Roll No: ", ""))

        AlertDialog.Builder(requireContext())
            .setTitle("Edit Profile")
            .setView(dialogView)
            .setPositiveButton("Save") { _, _ ->
                val editor = sharedPreferences.edit()
                editor.putString("name", etName.text.toString())
                editor.putString("rollno", etRoll.text.toString())
                editor.apply()

                tvName.text = etName.text.toString()
                tvRollNo.text = "Roll No: ${etRoll.text}"
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    // 🔷 Handle image selection
//    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
//        super.onActivityResult(requestCode, resultCode, data)
//        if (resultCode == AppCompatActivity.RESULT_OK && requestCode == pickImage) {
//            imageUri = data?.data
//            profileImage.setImageURI(imageUri)
//        }
//    }
//}
}
