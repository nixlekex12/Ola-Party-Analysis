package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import biz.CInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetJoinApplyStatusRes extends AndroidMessage<GetJoinApplyStatusRes, Builder> {
    public static final ProtoAdapter<GetJoinApplyStatusRes> ADAPTER = null;
    public static final Parcelable.Creator<GetJoinApplyStatusRes> CREATOR = null;
    public static final Boolean DEFAULT_FAMILY_CREATE_APPLY = null;
    public static final Long DEFAULT_FAMILY_CREATE_FROZE_SECONDS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 11)
    public final List<String> apply_cids;

    @WireField(adapter = "biz.CInfo#ADAPTER", tag = 10)
    public final CInfo cinfo;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 12)
    public final Boolean family_create_apply;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 14)
    public final Long family_create_froze_seconds;

    @WireField(adapter = "net.ihago.channel.srv.mgr.FamilyCreateTogetherInfo#ADAPTER", tag = 13)
    public final FamilyCreateTogetherInfo family_create_together_info;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetJoinApplyStatusRes, Builder> {
        public List<String> apply_cids;
        public CInfo cinfo;
        public boolean family_create_apply;
        public long family_create_froze_seconds;
        public FamilyCreateTogetherInfo family_create_together_info;
        public Result result;

        public Builder() {
            this.apply_cids = Internal.newMutableList();
        }

        public Builder apply_cids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.apply_cids = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetJoinApplyStatusRes build() {
            return new GetJoinApplyStatusRes(this.result, this.cinfo, this.apply_cids, Boolean.valueOf(this.family_create_apply), this.family_create_together_info, Long.valueOf(this.family_create_froze_seconds), super.buildUnknownFields());
        }

        public Builder cinfo(CInfo r1) {
            this.cinfo = r1;
            return this;
        }

        public Builder family_create_apply(Boolean r1) {
            this.family_create_apply = r1.booleanValue();
            return this;
        }

        public Builder family_create_froze_seconds(Long r3) {
            this.family_create_froze_seconds = r3.longValue();
            return this;
        }

        public Builder family_create_together_info(FamilyCreateTogetherInfo r1) {
            this.family_create_together_info = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetJoinApplyStatusRes> r0 = ProtoAdapter.newMessageAdapter(GetJoinApplyStatusRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_FAMILY_CREATE_APPLY = Boolean.FALSE;
        DEFAULT_FAMILY_CREATE_FROZE_SECONDS = 0L;
    }

    public GetJoinApplyStatusRes(Result r9, CInfo r10, List<String> r11, Boolean r12, FamilyCreateTogetherInfo r13, Long r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public GetJoinApplyStatusRes(Result r2, CInfo r3, List<String> r4, Boolean r5, FamilyCreateTogetherInfo r6, Long r7, ByteString r8) {
        super(ADAPTER, r8);
        this.result = r2;
        this.cinfo = r3;
        this.apply_cids = Internal.immutableCopyOf("apply_cids", r4);
        this.family_create_apply = r5;
        this.family_create_together_info = r6;
        this.family_create_froze_seconds = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetJoinApplyStatusRes) == true) goto L8;
        return false;
    L8:
        GetJoinApplyStatusRes r6 = (GetJoinApplyStatusRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L23;
        if (Internal.equals(this.cinfo, r6.cinfo) == false) goto L23;
        if (this.apply_cids.equals(r6.apply_cids) == false) goto L23;
        if (Internal.equals(this.family_create_apply, r6.family_create_apply) == false) goto L23;
        if (Internal.equals(this.family_create_together_info, r6.family_create_together_info) == false) goto L23;
        if (Internal.equals(this.family_create_froze_seconds, r6.family_create_froze_seconds) == false) goto L23;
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
        CInfo r6 = this.cinfo;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this.apply_cids.hashCode()) * 37;
        Boolean r9 = this.family_create_apply;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        FamilyCreateTogetherInfo r12 = this.family_create_together_info;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.family_create_froze_seconds;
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
        r0.cinfo = this.cinfo;
        r0.apply_cids = Internal.copyOf(this.apply_cids);
        r0.family_create_apply = this.family_create_apply.booleanValue();
        r0.family_create_together_info = this.family_create_together_info;
        r0.family_create_froze_seconds = this.family_create_froze_seconds.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
