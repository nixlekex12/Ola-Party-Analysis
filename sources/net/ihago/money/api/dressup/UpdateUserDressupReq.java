package net.ihago.money.api.dressup;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class UpdateUserDressupReq extends AndroidMessage<UpdateUserDressupReq, Builder> {
    public static final ProtoAdapter<UpdateUserDressupReq> ADAPTER = null;
    public static final Parcelable.Creator<UpdateUserDressupReq> CREATOR = null;
    public static final String DEFAULT_CUSTOM_FACE_DATA = "";
    public static final Integer DEFAULT_GENDER = null;
    public static final Boolean DEFAULT_UPDATE_FACE_DATA = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String custom_face_data;

    @WireField(adapter = "net.ihago.money.api.dressup.DressItem#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<DressItem> dress_infos;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer gender;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 10)
    public final Boolean update_face_data;

    public static final class Builder extends Message.Builder<UpdateUserDressupReq, Builder> {
        public String custom_face_data;
        public List<DressItem> dress_infos;
        public int gender;
        public boolean update_face_data;

        public Builder() {
            this.dress_infos = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UpdateUserDressupReq build() {
            return new UpdateUserDressupReq(Integer.valueOf(this.gender), this.dress_infos, Boolean.valueOf(this.update_face_data), this.custom_face_data, super.buildUnknownFields());
        }

        public Builder custom_face_data(String r1) {
            this.custom_face_data = r1;
            return this;
        }

        public Builder dress_infos(List<DressItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.dress_infos = r1;
            return this;
        }

        public Builder gender(Integer r1) {
            this.gender = r1.intValue();
            return this;
        }

        public Builder update_face_data(Boolean r1) {
            this.update_face_data = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<UpdateUserDressupReq> r0 = ProtoAdapter.newMessageAdapter(UpdateUserDressupReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_GENDER = 0;
        DEFAULT_UPDATE_FACE_DATA = Boolean.FALSE;
    }

    public UpdateUserDressupReq(Integer r7, List<DressItem> r8, Boolean r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public UpdateUserDressupReq(Integer r2, List<DressItem> r3, Boolean r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        this.gender = r2;
        this.dress_infos = Internal.immutableCopyOf("dress_infos", r3);
        this.update_face_data = r4;
        this.custom_face_data = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UpdateUserDressupReq) == true) goto L8;
        return false;
    L8:
        UpdateUserDressupReq r6 = (UpdateUserDressupReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.gender, r6.gender) == false) goto L19;
        if (this.dress_infos.equals(r6.dress_infos) == false) goto L19;
        if (Internal.equals(this.update_face_data, r6.update_face_data) == false) goto L19;
        if (Internal.equals(this.custom_face_data, r6.custom_face_data) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.gender;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.dress_infos.hashCode()) * 37;
        Boolean r6 = this.update_face_data;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.custom_face_data;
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
        r0.gender = this.gender.intValue();
        r0.dress_infos = Internal.copyOf(this.dress_infos);
        r0.update_face_data = this.update_face_data.booleanValue();
        r0.custom_face_data = this.custom_face_data;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
