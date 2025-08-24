package com.taiyo.noticeapp.api;


import com.taiyo.noticeapp.model.Group;
import com.taiyo.noticeapp.model.Message;


import java.util.List;
import java.util.Map;


import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Path;


public interface ApiService {
    @POST("/login")
    Call<Map<String, String>> login(@Body Map<String, String> creds);


    @GET("/groups")
    Call<List<Group>> groups(@Header("Authorization") String token);


    @GET("/messages/{groupId}")
    Call<List<Message>> messages(@Header("Authorization") String token, @Path("groupId") String groupId);
}