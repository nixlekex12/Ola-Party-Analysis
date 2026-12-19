package net.ihago.money.api.newcomerguide;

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
public final class NewComerEnterRoomRes extends AndroidMessage<NewComerEnterRoomRes, Builder> {
    public static final ProtoAdapter<NewComerEnterRoomRes> ADAPTER = null;
    public static final Parcelable.Creator<NewComerEnterRoomRes> CREATOR = null;
    public static final Long DEFAULT_IS_NEW_COMER = null;
    public static final Boolean DEFAULT_IS_WHITE_USER = null;
    public static final Long DEFAULT_LABEL_ID = null;
    public static final Long DEFAULT_SEQUENCE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long is_new_comer;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 5)
    public final Boolean is_white_user;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long label_id;

    @WireField(adapter = "net.ihago.money.api.newcomerguide.LabelInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 6)
    public final List<LabelInfo> label_list;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long sequence;

    public static final class Builder extends Message.Builder<NewComerEnterRoomRes, Builder> {
        public long is_new_comer;
        public boolean is_white_user;
        public long label_id;
        public List<LabelInfo> label_list;
        public Result result;
        public long sequence;

        public Builder() {
            this.label_list = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public NewComerEnterRoomRes build() {
            return new NewComerEnterRoomRes(this.result, Long.valueOf(this.sequence), Long.valueOf(this.is_new_comer), Boolean.valueOf(this.is_white_user), this.label_list, Long.valueOf(this.label_id), super.buildUnknownFields());
        }

        public Builder is_new_comer(Long r3) {
            this.is_new_comer = r3.longValue();
            return this;
        }

        public Builder is_white_user(Boolean r1) {
            this.is_white_user = r1.booleanValue();
            return this;
        }

        public Builder label_id(Long r3) {
            this.label_id = r3.longValue();
            return this;
        }

        public Builder label_list(List<LabelInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.label_list = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder sequence(Long r3) {
            this.sequence = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<NewComerEnterRoomRes> r0 = ProtoAdapter.newMessageAdapter(NewComerEnterRoomRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SEQUENCE = 0L;
        DEFAULT_IS_NEW_COMER = 0L;
        DEFAULT_IS_WHITE_USER = Boolean.FALSE;
        DEFAULT_LABEL_ID = 0L;
    }

    public NewComerEnterRoomRes(Result r9, Long r10, Long r11, Boolean r12, List<LabelInfo> r13, Long r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public NewComerEnterRoomRes(Result r2, Long r3, Long r4, Boolean r5, List<LabelInfo> r6, Long r7, ByteString r8) {
        super(ADAPTER, r8);
        this.result = r2;
        this.sequence = r3;
        this.is_new_comer = r4;
        this.is_white_user = r5;
        this.label_list = Internal.immutableCopyOf("label_list", r6);
        this.label_id = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof NewComerEnterRoomRes) == true) goto L8;
        return false;
    L8:
        NewComerEnterRoomRes r6 = (NewComerEnterRoomRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L23;
        if (Internal.equals(this.sequence, r6.sequence) == false) goto L23;
        if (Internal.equals(this.is_new_comer, r6.is_new_comer) == false) goto L23;
        if (Internal.equals(this.is_white_user, r6.is_white_user) == false) goto L23;
        if (this.label_list.equals(r6.label_list) == false) goto L23;
        if (Internal.equals(this.label_id, r6.label_id) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.sequence;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.is_new_comer;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.is_white_user;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (((r11 + r13) * 37) + this.label_list.hashCode()) * 37;
        Long r15 = this.label_id;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L25:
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
        r0.sequence = this.sequence.longValue();
        r0.is_new_comer = this.is_new_comer.longValue();
        r0.is_white_user = this.is_white_user.booleanValue();
        r0.label_list = Internal.copyOf(this.label_list);
        r0.label_id = this.label_id.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
