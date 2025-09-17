package com.example.school_login;


import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

public interface Api {

    @FormUrlEncoded
    @POST("data.php?apicall=signup")
    Call<ResponseBody> signup(
            @Field("username") String username,
            @Field("email") String email,
            @Field("gender") String gender,
            @Field("mobile") String mobile,
            @Field("password") String password
    );

    @FormUrlEncoded
    @POST("data.php?apicall=login")
    Call<ResponseBody> login(
            @Field("userid") String userid,
            @Field("password") String password
    );
}
