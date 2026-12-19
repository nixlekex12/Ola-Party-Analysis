package net.ihago.rec.srv.usertag;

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
public final class AdminTagListRes extends AndroidMessage<AdminTagListRes, Builder> {
    public static final ProtoAdapter<AdminTagListRes> ADAPTER = null;
    public static final Parcelable.Creator<AdminTagListRes> CREATOR = null;
    public static final Long DEFAULT_ALL_SIZE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long all_size;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.rec.srv.usertag.AdminUserTagConf#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<AdminUserTagConf> userTagConfs;

    public static final class Builder extends Message.Builder<AdminTagListRes, Builder> {
        public long all_size;
        public Result result;
        public List<AdminUserTagConf> userTagConfs;

        public Builder() {
            this.userTagConfs = Internal.newMutableList();
        }

        public Builder all_size(Long r3) {
            this.all_size = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public AdminTagListRes build() {
            return new AdminTagListRes(this.result, this.userTagConfs, Long.valueOf(this.all_size), super.buildUnknownFields());
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder userTagConfs(List<AdminUserTagConf> r1) {
            Internal.checkElementsNotNull(r1);
            this.userTagConfs = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<AdminTagListRes> r0 = ProtoAdapter.newMessageAdapter(AdminTagListRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ALL_SIZE = 0L;
    }

    public AdminTagListRes(Result r2, List<AdminUserTagConf> r3, Long r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public AdminTagListRes(Result r2, List<AdminUserTagConf> r3, Long r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.userTagConfs = Internal.immutableCopyOf("userTagConfs", r3);
        this.all_size = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AdminTagListRes) == true) goto L8;
        return false;
    L8:
        AdminTagListRes r6 = (AdminTagListRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (this.userTagConfs.equals(r6.userTagConfs) == false) goto L17;
        if (Internal.equals(this.all_size, r6.all_size) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.userTagConfs.hashCode()) * 37;
        Long r6 = this.all_size;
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
        r0.result = this.result;
        r0.userTagConfs = Internal.copyOf(this.userTagConfs);
        r0.all_size = this.all_size.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
