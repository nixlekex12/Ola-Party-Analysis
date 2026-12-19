package net.ihago.base.srv.splash;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetUserSplashListRes extends AndroidMessage<GetUserSplashListRes, Builder> {
    public static final ProtoAdapter<GetUserSplashListRes> ADAPTER = null;
    public static final Parcelable.Creator<GetUserSplashListRes> CREATOR = null;
    public static final String DEFAULT_PRELOAD_VERSION = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.base.srv.splash.UserPreloadSplashInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<UserPreloadSplashInfo> preload_splashes;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String preload_version;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.base.srv.splash.UserSplashConfig#ADAPTER", label = WireField.Label.REPEATED, tag = 4)
    public final List<UserSplashConfig> splashes;

    public static final class Builder extends Message.Builder<GetUserSplashListRes, Builder> {
        public List<UserPreloadSplashInfo> preload_splashes;
        public String preload_version;
        public Result result;
        public List<UserSplashConfig> splashes;

        public Builder() {
            this.preload_splashes = Internal.newMutableList();
            this.splashes = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetUserSplashListRes build() {
            return new GetUserSplashListRes(this.result, this.preload_splashes, this.preload_version, this.splashes, super.buildUnknownFields());
        }

        public Builder preload_splashes(List<UserPreloadSplashInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.preload_splashes = r1;
            return this;
        }

        public Builder preload_version(String r1) {
            this.preload_version = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder splashes(List<UserSplashConfig> r1) {
            Internal.checkElementsNotNull(r1);
            this.splashes = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetUserSplashListRes> r0 = ProtoAdapter.newMessageAdapter(GetUserSplashListRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetUserSplashListRes(Result r7, List<UserPreloadSplashInfo> r8, String r9, List<UserSplashConfig> r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetUserSplashListRes(Result r2, List<UserPreloadSplashInfo> r3, String r4, List<UserSplashConfig> r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.preload_splashes = Internal.immutableCopyOf("preload_splashes", r3);
        this.preload_version = r4;
        this.splashes = Internal.immutableCopyOf("splashes", r5);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetUserSplashListRes) == true) goto L8;
        return false;
    L8:
        GetUserSplashListRes r6 = (GetUserSplashListRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (this.preload_splashes.equals(r6.preload_splashes) == false) goto L19;
        if (Internal.equals(this.preload_version, r6.preload_version) == false) goto L19;
        if (this.splashes.equals(r6.splashes) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.preload_splashes.hashCode()) * 37;
        String r6 = this.preload_version;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((r5 + r3) * 37) + this.splashes.hashCode();
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.result = this.result;
        r0.preload_splashes = Internal.copyOf(this.preload_splashes);
        r0.preload_version = this.preload_version;
        r0.splashes = Internal.copyOf(this.splashes);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
