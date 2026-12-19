package net.ihago.money.api.anchorlevel;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetAnchorLevelUpgradeRes extends AndroidMessage<GetAnchorLevelUpgradeRes, Builder> {
    public static final ProtoAdapter<GetAnchorLevelUpgradeRes> ADAPTER = null;
    public static final Parcelable.Creator<GetAnchorLevelUpgradeRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.anchorlevel.SubLevelConfig#ADAPTER", tag = 3)
    public final SubLevelConfig current_level_info;

    @WireField(adapter = "net.ihago.money.api.anchorlevel.ParentSimple#ADAPTER", tag = 6)
    public final ParentSimple current_parent;

    @WireField(adapter = "net.ihago.money.api.anchorlevel.SubLevelConfig#ADAPTER", tag = 4)
    public final SubLevelConfig next_level_info;

    @WireField(adapter = "net.ihago.money.api.anchorlevel.ParentSimple#ADAPTER", tag = 7)
    public final ParentSimple next_parent;

    @WireField(adapter = "net.ihago.money.api.anchorlevel.SubLevelConfig#ADAPTER", tag = 2)
    public final SubLevelConfig old_level_info;

    @WireField(adapter = "net.ihago.money.api.anchorlevel.ParentSimple#ADAPTER", tag = 5)
    public final ParentSimple old_parent;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetAnchorLevelUpgradeRes, Builder> {
        public SubLevelConfig current_level_info;
        public ParentSimple current_parent;
        public SubLevelConfig next_level_info;
        public ParentSimple next_parent;
        public SubLevelConfig old_level_info;
        public ParentSimple old_parent;
        public Result result;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetAnchorLevelUpgradeRes build() {
            return new GetAnchorLevelUpgradeRes(this.result, this.old_level_info, this.current_level_info, this.next_level_info, this.old_parent, this.current_parent, this.next_parent, super.buildUnknownFields());
        }

        public Builder current_level_info(SubLevelConfig r1) {
            this.current_level_info = r1;
            return this;
        }

        public Builder current_parent(ParentSimple r1) {
            this.current_parent = r1;
            return this;
        }

        public Builder next_level_info(SubLevelConfig r1) {
            this.next_level_info = r1;
            return this;
        }

        public Builder next_parent(ParentSimple r1) {
            this.next_parent = r1;
            return this;
        }

        public Builder old_level_info(SubLevelConfig r1) {
            this.old_level_info = r1;
            return this;
        }

        public Builder old_parent(ParentSimple r1) {
            this.old_parent = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetAnchorLevelUpgradeRes> r0 = ProtoAdapter.newMessageAdapter(GetAnchorLevelUpgradeRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetAnchorLevelUpgradeRes(Result r10, SubLevelConfig r11, SubLevelConfig r12, SubLevelConfig r13, ParentSimple r14, ParentSimple r15, ParentSimple r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public GetAnchorLevelUpgradeRes(Result r2, SubLevelConfig r3, SubLevelConfig r4, SubLevelConfig r5, ParentSimple r6, ParentSimple r7, ParentSimple r8, ByteString r9) {
        super(ADAPTER, r9);
        this.result = r2;
        this.old_level_info = r3;
        this.current_level_info = r4;
        this.next_level_info = r5;
        this.old_parent = r6;
        this.current_parent = r7;
        this.next_parent = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetAnchorLevelUpgradeRes) == true) goto L8;
        return false;
    L8:
        GetAnchorLevelUpgradeRes r6 = (GetAnchorLevelUpgradeRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L25;
        if (Internal.equals(this.old_level_info, r6.old_level_info) == false) goto L25;
        if (Internal.equals(this.current_level_info, r6.current_level_info) == false) goto L25;
        if (Internal.equals(this.next_level_info, r6.next_level_info) == false) goto L25;
        if (Internal.equals(this.old_parent, r6.old_parent) == false) goto L25;
        if (Internal.equals(this.current_parent, r6.current_parent) == false) goto L25;
        if (Internal.equals(this.next_parent, r6.next_parent) == false) goto L25;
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
        SubLevelConfig r6 = this.old_level_info;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        SubLevelConfig r9 = this.current_level_info;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        SubLevelConfig r12 = this.next_level_info;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        ParentSimple r15 = this.old_parent;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        ParentSimple r18 = this.current_parent;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        ParentSimple r21 = this.next_parent;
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
        r0.old_level_info = this.old_level_info;
        r0.current_level_info = this.current_level_info;
        r0.next_level_info = this.next_level_info;
        r0.old_parent = this.old_parent;
        r0.current_parent = this.current_parent;
        r0.next_parent = this.next_parent;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
