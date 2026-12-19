package net.ihago.money.api.adsleaderboard;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Page;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetPrivilegeListRes extends AndroidMessage<GetPrivilegeListRes, Builder> {
    public static final ProtoAdapter<GetPrivilegeListRes> ADAPTER = null;
    public static final Parcelable.Creator<GetPrivilegeListRes> CREATOR = null;
    public static final Long DEFAULT_USER_SCORE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "common.Page#ADAPTER", tag = 2)
    public final Page page;

    @WireField(adapter = "net.ihago.money.api.adsleaderboard.PrivilegeItem#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<PrivilegeItem> privilege_list;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 20)
    public final Long user_score;

    public static final class Builder extends Message.Builder<GetPrivilegeListRes, Builder> {
        public Page page;
        public List<PrivilegeItem> privilege_list;
        public Result result;
        public long user_score;

        public Builder() {
            this.privilege_list = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetPrivilegeListRes build() {
            return new GetPrivilegeListRes(this.result, this.page, this.privilege_list, Long.valueOf(this.user_score), super.buildUnknownFields());
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }

        public Builder privilege_list(List<PrivilegeItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.privilege_list = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder user_score(Long r3) {
            this.user_score = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetPrivilegeListRes> r0 = ProtoAdapter.newMessageAdapter(GetPrivilegeListRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_USER_SCORE = 0L;
    }

    public GetPrivilegeListRes(Result r7, Page r8, List<PrivilegeItem> r9, Long r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetPrivilegeListRes(Result r2, Page r3, List<PrivilegeItem> r4, Long r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.page = r3;
        this.privilege_list = Internal.immutableCopyOf("privilege_list", r4);
        this.user_score = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetPrivilegeListRes) == true) goto L8;
        return false;
    L8:
        GetPrivilegeListRes r6 = (GetPrivilegeListRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (Internal.equals(this.page, r6.page) == false) goto L19;
        if (this.privilege_list.equals(r6.privilege_list) == false) goto L19;
        if (Internal.equals(this.user_score, r6.user_score) == false) goto L19;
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
        int r5 = (r1 + r4) * 37;
        Page r6 = this.page;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this.privilege_list.hashCode()) * 37;
        Long r9 = this.user_score;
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
        r0.page = this.page;
        r0.privilege_list = Internal.copyOf(this.privilege_list);
        r0.user_score = this.user_score.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
