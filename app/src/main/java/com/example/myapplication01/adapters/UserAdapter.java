package com.example.myapplication01.adapters;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.myapplication01.R;
import com.example.myapplication01.UserFormActivity;
import com.example.myapplication01.dao.UserDao;
import com.example.myapplication01.model.User;

import java.util.List;

public class UserAdapter extends ArrayAdapter<User> {
    private List<User> lUser;
    private Context mUserContext;
    private int resourceLayout;

    public UserAdapter(@NonNull Context context, int resourceLayout, List<User> lUsers) {
        super(context, resourceLayout, lUsers);
        this.mUserContext = context;
        this.resourceLayout = resourceLayout;
        this.lUser = lUsers;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent){
        View view = convertView;
        if(view == null)
        {
            view = LayoutInflater.from(mUserContext).inflate(this.resourceLayout, parent, false);
        }
        User user = lUser.get(position);

        TextView txtId = (TextView) view.findViewById(R.id.txtId);
        TextView txtNombre = (TextView) view.findViewById(R.id.txtNombre);
        TextView txtApellido = (TextView) view.findViewById(R.id.txtApellido);
        TextView txtTelefono =  (TextView) view.findViewById(R.id.txtTelefono);
        TextView txtCorreo = (TextView) view.findViewById(R.id.txtCorreo);
        ImageButton btnDelete = (ImageButton) view.findViewById(R.id.btnDeleteUser);
        ImageButton btnEdit = (ImageButton) view.findViewById(R.id.btnEditUser);

        txtId.setText(Integer.toString(user.getId()));
        txtNombre.setText(user.getNombre());
        txtApellido.setText(user.getApellido());
        txtTelefono.setText(user.getTelefono());
        txtCorreo.setText(user.getCorreo());

        UserDao userDao = new UserDao(mUserContext);
        btnDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(mUserContext, "" + user.getId(), Toast.LENGTH_SHORT).show();
                userDao.Delete(user.getId());
                remove(user);
                notifyDataSetChanged();
            }
        });

            btnEdit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(mUserContext, UserFormActivity.class);
                intent.putExtra("user", user);
                mUserContext.startActivity(intent);
            }
        });


        return view;
    }
}
