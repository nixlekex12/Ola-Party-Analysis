package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Page;
import common.Result;
import java.util.List;
import net.ihago.money.api.newuserlabel.Label;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetOnlinesRes extends AndroidMessage<GetOnlinesRes, Builder> {
    public static final ProtoAdapter<GetOnlinesRes> ADAPTER = null;
    public static final Parcelable.Creator<GetOnlinesRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.channel.srv.mgr.NewUserInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 16)
    public final List<NewUserInfo> new_user_infos;

    @WireField(adapter = "net.ihago.money.api.newuserlabel.Label#ADAPTER", tag = 17)
    public final Label new_user_label;

    @WireField(adapter = "common.Page#ADAPTER", tag = 2)
    public final Page page;

    @WireField(adapter = "net.ihago.channel.srv.mgr.PotentialUser#ADAPTER", label = WireField.Label.REPEATED, tag = 15)
    public final List<PotentialUser> potential_user;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.channel.srv.mgr.CardInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 13)
    public final List<CardInfo> uid_cards;

    @WireField(adapter = "net.ihago.channel.srv.mgr.ComerFlagInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 14)
    public final List<ComerFlagInfo> uid_comer_flags;

    @WireField(adapter = "net.ihago.channel.srv.mgr.WearingInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 12)
    public final List<WearingInfo> uid_wears;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 10)
    public final List<Long> uids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 11)
    public final List<Long> vip_uids;

    public static final class Builder extends Message.Builder<GetOnlinesRes, Builder> {
        public List<NewUserInfo> new_user_infos;
        public Label new_user_label;
        public Page page;
        public List<PotentialUser> potential_user;
        public Result result;
        public List<CardInfo> uid_cards;
        public List<ComerFlagInfo> uid_comer_flags;
        public List<WearingInfo> uid_wears;
        public List<Long> uids;
        public List<Long> vip_uids;

        public Builder() {
            this.uids = Internal.newMutableList();
            this.vip_uids = Internal.newMutableList();
            this.uid_wears = Internal.newMutableList();
            this.uid_cards = Internal.newMutableList();
            this.uid_comer_flags = Internal.newMutableList();
            this.potential_user = Internal.newMutableList();
            this.new_user_infos = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetOnlinesRes build() {
            return new GetOnlinesRes(this.result, this.page, this.uids, this.vip_uids, this.uid_wears, this.uid_cards, this.uid_comer_flags, this.potential_user, this.new_user_infos, this.new_user_label, super.buildUnknownFields());
        }

        public Builder new_user_infos(List<NewUserInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.new_user_infos = r1;
            return this;
        }

        public Builder new_user_label(Label r1) {
            this.new_user_label = r1;
            return this;
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }

        public Builder potential_user(List<PotentialUser> r1) {
            Internal.checkElementsNotNull(r1);
            this.potential_user = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder uid_cards(List<CardInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.uid_cards = r1;
            return this;
        }

        public Builder uid_comer_flags(List<ComerFlagInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.uid_comer_flags = r1;
            return this;
        }

        public Builder uid_wears(List<WearingInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.uid_wears = r1;
            return this;
        }

        public Builder uids(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.uids = r1;
            return this;
        }

        public Builder vip_uids(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.vip_uids = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetOnlinesRes> r0 = ProtoAdapter.newMessageAdapter(GetOnlinesRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetOnlinesRes(Result r13, Page r14, List<Long> r15, List<Long> r16, List<WearingInfo> r17, List<CardInfo> r18, List<ComerFlagInfo> r19, List<PotentialUser> r20, List<NewUserInfo> r21, Label r22) {
        this(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, ByteString.EMPTY);
    }

    public GetOnlinesRes(Result r2, Page r3, List<Long> r4, List<Long> r5, List<WearingInfo> r6, List<CardInfo> r7, List<ComerFlagInfo> r8, List<PotentialUser> r9, List<NewUserInfo> r10, Label r11, ByteString r12) {
        super(ADAPTER, r12);
        this.result = r2;
        this.page = r3;
        this.uids = Internal.immutableCopyOf("uids", r4);
        this.vip_uids = Internal.immutableCopyOf("vip_uids", r5);
        this.uid_wears = Internal.immutableCopyOf("uid_wears", r6);
        this.uid_cards = Internal.immutableCopyOf("uid_cards", r7);
        this.uid_comer_flags = Internal.immutableCopyOf("uid_comer_flags", r8);
        this.potential_user = Internal.immutableCopyOf("potential_user", r9);
        this.new_user_infos = Internal.immutableCopyOf("new_user_infos", r10);
        this.new_user_label = r11;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetOnlinesRes) == true) goto L8;
        return false;
    L8:
        GetOnlinesRes r6 = (GetOnlinesRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L31:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L31;
        if (Internal.equals(this.page, r6.page) == false) goto L31;
        if (this.uids.equals(r6.uids) == false) goto L31;
        if (this.vip_uids.equals(r6.vip_uids) == false) goto L31;
        if (this.uid_wears.equals(r6.uid_wears) == false) goto L31;
        if (this.uid_cards.equals(r6.uid_cards) == false) goto L31;
        if (this.uid_comer_flags.equals(r6.uid_comer_flags) == false) goto L31;
        if (this.potential_user.equals(r6.potential_user) == false) goto L31;
        if (this.new_user_infos.equals(r6.new_user_infos) == false) goto L31;
        if (Internal.equals(this.new_user_label, r6.new_user_label) == false) goto L31;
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
        int r8 = (((((((((((((((r5 + r7) * 37) + this.uids.hashCode()) * 37) + this.vip_uids.hashCode()) * 37) + this.uid_wears.hashCode()) * 37) + this.uid_cards.hashCode()) * 37) + this.uid_comer_flags.hashCode()) * 37) + this.potential_user.hashCode()) * 37) + this.new_user_infos.hashCode()) * 37;
        Label r9 = this.new_user_label;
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
        r0.uids = Internal.copyOf(this.uids);
        r0.vip_uids = Internal.copyOf(this.vip_uids);
        r0.uid_wears = Internal.copyOf(this.uid_wears);
        r0.uid_cards = Internal.copyOf(this.uid_cards);
        r0.uid_comer_flags = Internal.copyOf(this.uid_comer_flags);
        r0.potential_user = Internal.copyOf(this.potential_user);
        r0.new_user_infos = Internal.copyOf(this.new_user_infos);
        r0.new_user_label = this.new_user_label;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
