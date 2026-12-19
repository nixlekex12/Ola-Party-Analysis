package com.snapchat.kit.sdk.login.networking;

import com.snapchat.kit.sdk.login.models.ExternalUsersData;
import com.snapchat.kit.sdk.login.models.GraphQLResponse;
import com.snapchat.kit.sdk.login.models.MePayload;
import com.snapchat.kit.sdk.login.models.UserDataResponse;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* JADX INFO: loaded from: classes4.dex */
public interface LoginClient {
    @POST("/v1/me")
    retrofit2.b<GraphQLResponse<ExternalUsersData>> fetchExternalUsersData(@Body MePayload r1);

    @POST("/v1/me")
    retrofit2.b<UserDataResponse> fetchMeData(@Body MePayload r1);
}
