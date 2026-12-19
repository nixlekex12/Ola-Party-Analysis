package net.ihago.money.api.paylevel;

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
public final class GetPayLevelAndPrivilegeRes extends AndroidMessage<GetPayLevelAndPrivilegeRes, Builder> {
    public static final ProtoAdapter<GetPayLevelAndPrivilegeRes> ADAPTER = null;
    public static final Parcelable.Creator<GetPayLevelAndPrivilegeRes> CREATOR = null;
    public static final Integer DEFAULT_CURRENT_EXP = null;
    public static final Integer DEFAULT_CURRENT_LEVEL = null;
    public static final Boolean DEFAULT_USE_NEW_VERSION = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer current_exp;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer current_level;

    @WireField(adapter = "net.ihago.money.api.paylevel.PayLevelInfo#ADAPTER", tag = 4)
    public final PayLevelInfo last_level_base;

    @WireField(adapter = "net.ihago.money.api.paylevel.PayLevelInfo#ADAPTER", tag = 5)
    public final PayLevelInfo next_level_base;

    @WireField(adapter = "net.ihago.money.api.paylevel.PraiseInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 6)
    public final List<PraiseInfo> prize_infos;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 7)
    public final Boolean use_new_version;

    @WireField(adapter = "net.ihago.money.api.paylevel.UserProtectInfo#ADAPTER", tag = 8)
    public final UserProtectInfo user_protect_info;

    public static final class Builder extends Message.Builder<GetPayLevelAndPrivilegeRes, Builder> {
        public int current_exp;
        public int current_level;
        public PayLevelInfo last_level_base;
        public PayLevelInfo next_level_base;
        public List<PraiseInfo> prize_infos;
        public Result result;
        public boolean use_new_version;
        public UserProtectInfo user_protect_info;

        public Builder() {
            this.prize_infos = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetPayLevelAndPrivilegeRes build() {
            return new GetPayLevelAndPrivilegeRes(this.result, Integer.valueOf(this.current_level), Integer.valueOf(this.current_exp), this.last_level_base, this.next_level_base, this.prize_infos, Boolean.valueOf(this.use_new_version), this.user_protect_info, super.buildUnknownFields());
        }

        public Builder current_exp(Integer r1) {
            this.current_exp = r1.intValue();
            return this;
        }

        public Builder current_level(Integer r1) {
            this.current_level = r1.intValue();
            return this;
        }

        public Builder last_level_base(PayLevelInfo r1) {
            this.last_level_base = r1;
            return this;
        }

        public Builder next_level_base(PayLevelInfo r1) {
            this.next_level_base = r1;
            return this;
        }

        public Builder prize_infos(List<PraiseInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.prize_infos = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder use_new_version(Boolean r1) {
            this.use_new_version = r1.booleanValue();
            return this;
        }

        public Builder user_protect_info(UserProtectInfo r1) {
            this.user_protect_info = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetPayLevelAndPrivilegeRes> r0 = ProtoAdapter.newMessageAdapter(GetPayLevelAndPrivilegeRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_CURRENT_LEVEL = 0;
        DEFAULT_CURRENT_EXP = 0;
        DEFAULT_USE_NEW_VERSION = Boolean.FALSE;
    }

    public GetPayLevelAndPrivilegeRes(Result r11, Integer r12, Integer r13, PayLevelInfo r14, PayLevelInfo r15, List<PraiseInfo> r16, Boolean r17, UserProtectInfo r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public GetPayLevelAndPrivilegeRes(Result r2, Integer r3, Integer r4, PayLevelInfo r5, PayLevelInfo r6, List<PraiseInfo> r7, Boolean r8, UserProtectInfo r9, ByteString r10) {
        super(ADAPTER, r10);
        this.result = r2;
        this.current_level = r3;
        this.current_exp = r4;
        this.last_level_base = r5;
        this.next_level_base = r6;
        this.prize_infos = Internal.immutableCopyOf("prize_infos", r7);
        this.use_new_version = r8;
        this.user_protect_info = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetPayLevelAndPrivilegeRes) == true) goto L8;
        return false;
    L8:
        GetPayLevelAndPrivilegeRes r6 = (GetPayLevelAndPrivilegeRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L27;
        if (Internal.equals(this.current_level, r6.current_level) == false) goto L27;
        if (Internal.equals(this.current_exp, r6.current_exp) == false) goto L27;
        if (Internal.equals(this.last_level_base, r6.last_level_base) == false) goto L27;
        if (Internal.equals(this.next_level_base, r6.next_level_base) == false) goto L27;
        if (this.prize_infos.equals(r6.prize_infos) == false) goto L27;
        if (Internal.equals(this.use_new_version, r6.use_new_version) == false) goto L27;
        if (Internal.equals(this.user_protect_info, r6.user_protect_info) == false) goto L27;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.current_level;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.current_exp;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        PayLevelInfo r12 = this.last_level_base;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        PayLevelInfo r15 = this.next_level_base;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (((r14 + r16) * 37) + this.prize_infos.hashCode()) * 37;
        Boolean r18 = this.use_new_version;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        UserProtectInfo r21 = this.user_protect_info;
        if (r21 == null) goto L31;
        r3 = r21.hashCode();
    L31:
        int r22 = r20 + r3;
        this.hashCode = r22;
        return r22;
    L27:
        r19 = 0;
        goto L28
    L23:
        r16 = 0;
        goto L24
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
    L33:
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
        r0.current_level = this.current_level.intValue();
        r0.current_exp = this.current_exp.intValue();
        r0.last_level_base = this.last_level_base;
        r0.next_level_base = this.next_level_base;
        r0.prize_infos = Internal.copyOf(this.prize_infos);
        r0.use_new_version = this.use_new_version.booleanValue();
        r0.user_protect_info = this.user_protect_info;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
