package net.ihago.rec.srv.userlevel;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetUserLevelStaticDataReq extends AndroidMessage<GetUserLevelStaticDataReq, Builder> {
    public static final ProtoAdapter<GetUserLevelStaticDataReq> ADAPTER = null;
    public static final Parcelable.Creator<GetUserLevelStaticDataReq> CREATOR = null;
    public static final Boolean DEFAULT_AVATAR_FRAMEWORK = null;
    public static final Boolean DEFAULT_NAMEPLATE = null;
    public static final Boolean DEFAULT_NAME_PLATE_IMG_URL = null;
    public static final Boolean DEFAULT_NAME_PLATE_JUMP_URL = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean avatar_framework;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean name_plate_img_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean name_plate_jump_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public final Boolean nameplate;

    public static final class Builder extends Message.Builder<GetUserLevelStaticDataReq, Builder> {
        public boolean avatar_framework;
        public boolean name_plate_img_url;
        public boolean name_plate_jump_url;
        public boolean nameplate;

        public Builder() {
        }

        public Builder avatar_framework(Boolean r1) {
            this.avatar_framework = r1.booleanValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetUserLevelStaticDataReq build() {
            return new GetUserLevelStaticDataReq(Boolean.valueOf(this.nameplate), Boolean.valueOf(this.avatar_framework), Boolean.valueOf(this.name_plate_img_url), Boolean.valueOf(this.name_plate_jump_url), super.buildUnknownFields());
        }

        public Builder name_plate_img_url(Boolean r1) {
            this.name_plate_img_url = r1.booleanValue();
            return this;
        }

        public Builder name_plate_jump_url(Boolean r1) {
            this.name_plate_jump_url = r1.booleanValue();
            return this;
        }

        public Builder nameplate(Boolean r1) {
            this.nameplate = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetUserLevelStaticDataReq> r0 = ProtoAdapter.newMessageAdapter(GetUserLevelStaticDataReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Boolean r1 = Boolean.FALSE;
        DEFAULT_NAMEPLATE = r1;
        DEFAULT_AVATAR_FRAMEWORK = r1;
        DEFAULT_NAME_PLATE_IMG_URL = r1;
        DEFAULT_NAME_PLATE_JUMP_URL = r1;
    }

    public GetUserLevelStaticDataReq(Boolean r7, Boolean r8, Boolean r9, Boolean r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetUserLevelStaticDataReq(Boolean r2, Boolean r3, Boolean r4, Boolean r5, ByteString r6) {
        super(ADAPTER, r6);
        this.nameplate = r2;
        this.avatar_framework = r3;
        this.name_plate_img_url = r4;
        this.name_plate_jump_url = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetUserLevelStaticDataReq) == true) goto L8;
        return false;
    L8:
        GetUserLevelStaticDataReq r6 = (GetUserLevelStaticDataReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.nameplate, r6.nameplate) == false) goto L19;
        if (Internal.equals(this.avatar_framework, r6.avatar_framework) == false) goto L19;
        if (Internal.equals(this.name_plate_img_url, r6.name_plate_img_url) == false) goto L19;
        if (Internal.equals(this.name_plate_jump_url, r6.name_plate_jump_url) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Boolean r2 = this.nameplate;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.avatar_framework;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.name_plate_img_url;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.name_plate_jump_url;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.nameplate = this.nameplate.booleanValue();
        r0.avatar_framework = this.avatar_framework.booleanValue();
        r0.name_plate_img_url = this.name_plate_img_url.booleanValue();
        r0.name_plate_jump_url = this.name_plate_jump_url.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
