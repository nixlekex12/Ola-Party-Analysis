package net.ihago.base.srv.splash;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class SplashRankUserInfo extends AndroidMessage<SplashRankUserInfo, Builder> {
    public static final ProtoAdapter<SplashRankUserInfo> ADAPTER = null;
    public static final Parcelable.Creator<SplashRankUserInfo> CREATOR = null;
    public static final String DEFAULT_IMAGE = "";
    public static final String DEFAULT_NICK_NAME = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String image;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String nick_name;

    public static final class Builder extends Message.Builder<SplashRankUserInfo, Builder> {
        public String image;
        public String nick_name;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SplashRankUserInfo build() {
            return new SplashRankUserInfo(this.nick_name, this.image, super.buildUnknownFields());
        }

        public Builder image(String r1) {
            this.image = r1;
            return this;
        }

        public Builder nick_name(String r1) {
            this.nick_name = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<SplashRankUserInfo> r0 = ProtoAdapter.newMessageAdapter(SplashRankUserInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public SplashRankUserInfo(String r2, String r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public SplashRankUserInfo(String r2, String r3, ByteString r4) {
        super(ADAPTER, r4);
        this.nick_name = r2;
        this.image = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SplashRankUserInfo) == true) goto L8;
        return false;
    L8:
        SplashRankUserInfo r6 = (SplashRankUserInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.nick_name, r6.nick_name) == false) goto L15;
        if (Internal.equals(this.image, r6.image) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.nick_name;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.image;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = r5 + r3;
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
        r0.nick_name = this.nick_name;
        r0.image = this.image;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
