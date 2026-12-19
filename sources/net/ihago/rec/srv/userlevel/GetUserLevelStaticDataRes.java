package net.ihago.rec.srv.userlevel;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetUserLevelStaticDataRes extends AndroidMessage<GetUserLevelStaticDataRes, Builder> {
    public static final ProtoAdapter<GetUserLevelStaticDataRes> ADAPTER = null;
    public static final Parcelable.Creator<GetUserLevelStaticDataRes> CREATOR = null;
    public static final String DEFAULT_NAME_PLATE_IMG_URL = "";
    public static final String DEFAULT_NAME_PLATE_JUMP_URL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.rec.srv.userlevel.AvatarFramework#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<AvatarFramework> avatar_framework;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String name_plate_img_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String name_plate_jump_url;

    @WireField(adapter = "net.ihago.rec.srv.userlevel.LevelNamePlate#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<LevelNamePlate> name_plates;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetUserLevelStaticDataRes, Builder> {
        public List<AvatarFramework> avatar_framework;
        public String name_plate_img_url;
        public String name_plate_jump_url;
        public List<LevelNamePlate> name_plates;
        public Result result;

        public Builder() {
            this.name_plates = Internal.newMutableList();
            this.avatar_framework = Internal.newMutableList();
        }

        public Builder avatar_framework(List<AvatarFramework> r1) {
            Internal.checkElementsNotNull(r1);
            this.avatar_framework = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetUserLevelStaticDataRes build() {
            return new GetUserLevelStaticDataRes(this.result, this.name_plates, this.avatar_framework, this.name_plate_img_url, this.name_plate_jump_url, super.buildUnknownFields());
        }

        public Builder name_plate_img_url(String r1) {
            this.name_plate_img_url = r1;
            return this;
        }

        public Builder name_plate_jump_url(String r1) {
            this.name_plate_jump_url = r1;
            return this;
        }

        public Builder name_plates(List<LevelNamePlate> r1) {
            Internal.checkElementsNotNull(r1);
            this.name_plates = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetUserLevelStaticDataRes> r0 = ProtoAdapter.newMessageAdapter(GetUserLevelStaticDataRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetUserLevelStaticDataRes(Result r8, List<LevelNamePlate> r9, List<AvatarFramework> r10, String r11, String r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GetUserLevelStaticDataRes(Result r2, List<LevelNamePlate> r3, List<AvatarFramework> r4, String r5, String r6, ByteString r7) {
        super(ADAPTER, r7);
        this.result = r2;
        this.name_plates = Internal.immutableCopyOf("name_plates", r3);
        this.avatar_framework = Internal.immutableCopyOf("avatar_framework", r4);
        this.name_plate_img_url = r5;
        this.name_plate_jump_url = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetUserLevelStaticDataRes) == true) goto L8;
        return false;
    L8:
        GetUserLevelStaticDataRes r6 = (GetUserLevelStaticDataRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L21;
        if (this.name_plates.equals(r6.name_plates) == false) goto L21;
        if (this.avatar_framework.equals(r6.avatar_framework) == false) goto L21;
        if (Internal.equals(this.name_plate_img_url, r6.name_plate_img_url) == false) goto L21;
        if (Internal.equals(this.name_plate_jump_url, r6.name_plate_jump_url) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((((r1 + r4) * 37) + this.name_plates.hashCode()) * 37) + this.avatar_framework.hashCode()) * 37;
        String r6 = this.name_plate_img_url;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.name_plate_jump_url;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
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
        r0.name_plates = Internal.copyOf(this.name_plates);
        r0.avatar_framework = Internal.copyOf(this.avatar_framework);
        r0.name_plate_img_url = this.name_plate_img_url;
        r0.name_plate_jump_url = this.name_plate_jump_url;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
