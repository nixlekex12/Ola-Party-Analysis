package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import biz.CInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetFamilyCreateTogetherInfoRes extends AndroidMessage<GetFamilyCreateTogetherInfoRes, Builder> {
    public static final ProtoAdapter<GetFamilyCreateTogetherInfoRes> ADAPTER = null;
    public static final Parcelable.Creator<GetFamilyCreateTogetherInfoRes> CREATOR = null;
    public static final String DEFAULT_OTHER_FAMILY_NAME = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "biz.CInfo#ADAPTER", tag = 12)
    public final CInfo cinfo;

    @WireField(adapter = "net.ihago.channel.srv.mgr.FamilyCreateTogetherInfo#ADAPTER", tag = 10)
    public final FamilyCreateTogetherInfo info;

    @WireField(adapter = "net.ihago.channel.srv.mgr.FamilyCreateTogetherInviteInfo#ADAPTER", tag = 11)
    public final FamilyCreateTogetherInviteInfo invite_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String other_family_name;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetFamilyCreateTogetherInfoRes, Builder> {
        public CInfo cinfo;
        public FamilyCreateTogetherInfo info;
        public FamilyCreateTogetherInviteInfo invite_info;
        public String other_family_name;
        public Result result;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetFamilyCreateTogetherInfoRes build() {
            return new GetFamilyCreateTogetherInfoRes(this.result, this.info, this.invite_info, this.cinfo, this.other_family_name, super.buildUnknownFields());
        }

        public Builder cinfo(CInfo r1) {
            this.cinfo = r1;
            return this;
        }

        public Builder info(FamilyCreateTogetherInfo r1) {
            this.info = r1;
            return this;
        }

        public Builder invite_info(FamilyCreateTogetherInviteInfo r1) {
            this.invite_info = r1;
            return this;
        }

        public Builder other_family_name(String r1) {
            this.other_family_name = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetFamilyCreateTogetherInfoRes> r0 = ProtoAdapter.newMessageAdapter(GetFamilyCreateTogetherInfoRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetFamilyCreateTogetherInfoRes(Result r8, FamilyCreateTogetherInfo r9, FamilyCreateTogetherInviteInfo r10, CInfo r11, String r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GetFamilyCreateTogetherInfoRes(Result r2, FamilyCreateTogetherInfo r3, FamilyCreateTogetherInviteInfo r4, CInfo r5, String r6, ByteString r7) {
        super(ADAPTER, r7);
        this.result = r2;
        this.info = r3;
        this.invite_info = r4;
        this.cinfo = r5;
        this.other_family_name = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetFamilyCreateTogetherInfoRes) == true) goto L8;
        return false;
    L8:
        GetFamilyCreateTogetherInfoRes r6 = (GetFamilyCreateTogetherInfoRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L21;
        if (Internal.equals(this.info, r6.info) == false) goto L21;
        if (Internal.equals(this.invite_info, r6.invite_info) == false) goto L21;
        if (Internal.equals(this.cinfo, r6.cinfo) == false) goto L21;
        if (Internal.equals(this.other_family_name, r6.other_family_name) == false) goto L21;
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
        FamilyCreateTogetherInfo r6 = this.info;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        FamilyCreateTogetherInviteInfo r9 = this.invite_info;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        CInfo r12 = this.cinfo;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.other_family_name;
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
        r0.info = this.info;
        r0.invite_info = this.invite_info;
        r0.cinfo = this.cinfo;
        r0.other_family_name = this.other_family_name;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
