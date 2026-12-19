package net.ihago.money.api.dressup;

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
public final class UpdateUserDressupRes extends AndroidMessage<UpdateUserDressupRes, Builder> {
    public static final ProtoAdapter<UpdateUserDressupRes> ADAPTER = null;
    public static final Parcelable.Creator<UpdateUserDressupRes> CREATOR = null;
    public static final String DEFAULT_CUSTOM_FACE_DATA = "";
    public static final Integer DEFAULT_GENDER = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 30)
    public final String custom_face_data;

    @WireField(adapter = "net.ihago.money.api.dressup.DressItem#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<DressItem> dress_infos;

    @WireField(adapter = "net.ihago.money.api.dressup.ItemResult#ADAPTER", label = WireField.Label.REPEATED, tag = 20)
    public final List<ItemResult> fail_list;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 11)
    public final Integer gender;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<UpdateUserDressupRes, Builder> {
        public String custom_face_data;
        public List<DressItem> dress_infos;
        public List<ItemResult> fail_list;
        public int gender;
        public Result result;

        public Builder() {
            this.dress_infos = Internal.newMutableList();
            this.fail_list = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UpdateUserDressupRes build() {
            return new UpdateUserDressupRes(this.result, this.dress_infos, Integer.valueOf(this.gender), this.fail_list, this.custom_face_data, super.buildUnknownFields());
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

        public Builder fail_list(List<ItemResult> r1) {
            Internal.checkElementsNotNull(r1);
            this.fail_list = r1;
            return this;
        }

        public Builder gender(Integer r1) {
            this.gender = r1.intValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<UpdateUserDressupRes> r0 = ProtoAdapter.newMessageAdapter(UpdateUserDressupRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_GENDER = 0;
    }

    public UpdateUserDressupRes(Result r8, List<DressItem> r9, Integer r10, List<ItemResult> r11, String r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public UpdateUserDressupRes(Result r2, List<DressItem> r3, Integer r4, List<ItemResult> r5, String r6, ByteString r7) {
        super(ADAPTER, r7);
        this.result = r2;
        this.dress_infos = Internal.immutableCopyOf("dress_infos", r3);
        this.gender = r4;
        this.fail_list = Internal.immutableCopyOf("fail_list", r5);
        this.custom_face_data = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UpdateUserDressupRes) == true) goto L8;
        return false;
    L8:
        UpdateUserDressupRes r6 = (UpdateUserDressupRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L21;
        if (this.dress_infos.equals(r6.dress_infos) == false) goto L21;
        if (Internal.equals(this.gender, r6.gender) == false) goto L21;
        if (this.fail_list.equals(r6.fail_list) == false) goto L21;
        if (Internal.equals(this.custom_face_data, r6.custom_face_data) == false) goto L21;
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
        int r5 = (((r1 + r4) * 37) + this.dress_infos.hashCode()) * 37;
        Integer r6 = this.gender;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this.fail_list.hashCode()) * 37;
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
        r0.result = this.result;
        r0.dress_infos = Internal.copyOf(this.dress_infos);
        r0.gender = this.gender.intValue();
        r0.fail_list = Internal.copyOf(this.fail_list);
        r0.custom_face_data = this.custom_face_data;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
