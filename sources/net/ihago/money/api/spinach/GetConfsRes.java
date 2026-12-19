package net.ihago.money.api.spinach;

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
public final class GetConfsRes extends AndroidMessage<GetConfsRes, Builder> {
    public static final ProtoAdapter<GetConfsRes> ADAPTER = null;
    public static final Parcelable.Creator<GetConfsRes> CREATOR = null;
    public static final Integer DEFAULT_MAX_MEMBERS = null;
    public static final Integer DEFAULT_MIN_MEMBERS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.spinach.Conf#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<Conf> confs;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 13)
    public final Integer max_members;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 12)
    public final Integer min_members;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetConfsRes, Builder> {
        public List<Conf> confs;
        public int max_members;
        public int min_members;
        public Result result;

        public Builder() {
            this.confs = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetConfsRes build() {
            return new GetConfsRes(this.result, this.confs, Integer.valueOf(this.min_members), Integer.valueOf(this.max_members), super.buildUnknownFields());
        }

        public Builder confs(List<Conf> r1) {
            Internal.checkElementsNotNull(r1);
            this.confs = r1;
            return this;
        }

        public Builder max_members(Integer r1) {
            this.max_members = r1.intValue();
            return this;
        }

        public Builder min_members(Integer r1) {
            this.min_members = r1.intValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetConfsRes> r0 = ProtoAdapter.newMessageAdapter(GetConfsRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_MIN_MEMBERS = 0;
        DEFAULT_MAX_MEMBERS = 0;
    }

    public GetConfsRes(Result r7, List<Conf> r8, Integer r9, Integer r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetConfsRes(Result r2, List<Conf> r3, Integer r4, Integer r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.confs = Internal.immutableCopyOf("confs", r3);
        this.min_members = r4;
        this.max_members = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetConfsRes) == true) goto L8;
        return false;
    L8:
        GetConfsRes r6 = (GetConfsRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (this.confs.equals(r6.confs) == false) goto L19;
        if (Internal.equals(this.min_members, r6.min_members) == false) goto L19;
        if (Internal.equals(this.max_members, r6.max_members) == false) goto L19;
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
        int r5 = (((r1 + r4) * 37) + this.confs.hashCode()) * 37;
        Integer r6 = this.min_members;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.max_members;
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
        r0.confs = Internal.copyOf(this.confs);
        r0.min_members = this.min_members.intValue();
        r0.max_members = this.max_members.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
