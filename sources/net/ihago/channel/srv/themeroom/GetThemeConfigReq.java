package net.ihago.channel.srv.themeroom;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetThemeConfigReq extends AndroidMessage<GetThemeConfigReq, Builder> {
    public static final ProtoAdapter<GetThemeConfigReq> ADAPTER = null;
    public static final Parcelable.Creator<GetThemeConfigReq> CREATOR = null;
    public static final Boolean DEFAULT_RET_THEME_CNTS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public final Boolean ret_theme_cnts;

    public static final class Builder extends Message.Builder<GetThemeConfigReq, Builder> {
        public boolean ret_theme_cnts;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetThemeConfigReq build() {
            return new GetThemeConfigReq(Boolean.valueOf(this.ret_theme_cnts), super.buildUnknownFields());
        }

        public Builder ret_theme_cnts(Boolean r1) {
            this.ret_theme_cnts = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetThemeConfigReq> r0 = ProtoAdapter.newMessageAdapter(GetThemeConfigReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_RET_THEME_CNTS = Boolean.FALSE;
    }

    public GetThemeConfigReq(Boolean r2) {
        this(r2, ByteString.EMPTY);
    }

    public GetThemeConfigReq(Boolean r2, ByteString r3) {
        super(ADAPTER, r3);
        this.ret_theme_cnts = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetThemeConfigReq) == true) goto L8;
        return false;
    L8:
        GetThemeConfigReq r6 = (GetThemeConfigReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.ret_theme_cnts, r6.ret_theme_cnts) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Boolean r2 = this.ret_theme_cnts;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = r1 + r3;
        this.hashCode = r4;
        return r4;
    L7:
        r3 = 0;
        goto L8
    L10:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.ret_theme_cnts = this.ret_theme_cnts.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
