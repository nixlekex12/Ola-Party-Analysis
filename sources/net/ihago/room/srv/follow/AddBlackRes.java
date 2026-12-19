package net.ihago.room.srv.follow;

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
public final class AddBlackRes extends AndroidMessage<AddBlackRes, Builder> {
    public static final ProtoAdapter<AddBlackRes> ADAPTER = null;
    public static final Parcelable.Creator<AddBlackRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 12)
    public final List<Long> fail_uid;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 11)
    public final List<Long> suc_uid;

    public static final class Builder extends Message.Builder<AddBlackRes, Builder> {
        public List<Long> fail_uid;
        public Result result;
        public List<Long> suc_uid;

        public Builder() {
            this.suc_uid = Internal.newMutableList();
            this.fail_uid = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public AddBlackRes build() {
            return new AddBlackRes(this.result, this.suc_uid, this.fail_uid, super.buildUnknownFields());
        }

        public Builder fail_uid(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.fail_uid = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder suc_uid(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.suc_uid = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<AddBlackRes> r0 = ProtoAdapter.newMessageAdapter(AddBlackRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public AddBlackRes(Result r2, List<Long> r3, List<Long> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public AddBlackRes(Result r2, List<Long> r3, List<Long> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.suc_uid = Internal.immutableCopyOf("suc_uid", r3);
        this.fail_uid = Internal.immutableCopyOf("fail_uid", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AddBlackRes) == true) goto L8;
        return false;
    L8:
        AddBlackRes r6 = (AddBlackRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (this.suc_uid.equals(r6.suc_uid) == false) goto L17;
        if (this.fail_uid.equals(r6.fail_uid) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((((r1 + r3) * 37) + this.suc_uid.hashCode()) * 37) + this.fail_uid.hashCode();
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
        r0.result = this.result;
        r0.suc_uid = Internal.copyOf(this.suc_uid);
        r0.fail_uid = Internal.copyOf(this.fail_uid);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
