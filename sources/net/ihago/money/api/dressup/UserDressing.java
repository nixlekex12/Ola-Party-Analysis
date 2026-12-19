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
public final class UserDressing extends AndroidMessage<UserDressing, Builder> {
    public static final ProtoAdapter<UserDressing> ADAPTER = null;
    public static final Parcelable.Creator<UserDressing> CREATOR = null;
    public static final String DEFAULT_CUSTOM_FACE_DATA = "";
    public static final Integer DEFAULT_GENDER = null;
    public static final Integer DEFAULT_SKIN_COLOR = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String custom_face_data;

    @WireField(adapter = "net.ihago.money.api.dressup.DressItem#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<DressItem> dress_infos;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 11)
    public final Integer gender;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 12)
    public final Integer skin_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<UserDressing, Builder> {
        public String custom_face_data;
        public List<DressItem> dress_infos;
        public int gender;
        public int skin_color;
        public long uid;

        public Builder() {
            this.dress_infos = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UserDressing build() {
            return new UserDressing(Long.valueOf(this.uid), this.dress_infos, Integer.valueOf(this.gender), Integer.valueOf(this.skin_color), this.custom_face_data, super.buildUnknownFields());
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

        public Builder skin_color(Integer r1) {
            this.skin_color = r1.intValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<UserDressing> r0 = ProtoAdapter.newMessageAdapter(UserDressing.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_GENDER = 0;
        DEFAULT_SKIN_COLOR = 0;
    }

    public UserDressing(Long r8, List<DressItem> r9, Integer r10, Integer r11, String r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public UserDressing(Long r2, List<DressItem> r3, Integer r4, Integer r5, String r6, ByteString r7) {
        super(ADAPTER, r7);
        this.uid = r2;
        this.dress_infos = Internal.immutableCopyOf("dress_infos", r3);
        this.gender = r4;
        this.skin_color = r5;
        this.custom_face_data = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UserDressing) == true) goto L8;
        return false;
    L8:
        UserDressing r6 = (UserDressing) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L21;
        if (this.dress_infos.equals(r6.dress_infos) == false) goto L21;
        if (Internal.equals(this.gender, r6.gender) == false) goto L21;
        if (Internal.equals(this.skin_color, r6.skin_color) == false) goto L21;
        if (Internal.equals(this.custom_face_data, r6.custom_face_data) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.dress_infos.hashCode()) * 37;
        Integer r6 = this.gender;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.skin_color;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.custom_face_data;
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
        r0.uid = this.uid.longValue();
        r0.dress_infos = Internal.copyOf(this.dress_infos);
        r0.gender = this.gender.intValue();
        r0.skin_color = this.skin_color.intValue();
        r0.custom_face_data = this.custom_face_data;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
