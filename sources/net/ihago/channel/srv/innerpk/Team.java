package net.ihago.channel.srv.innerpk;

import android.os.Parcelable;
import biz.UserInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class Team extends AndroidMessage<Team, Builder> {
    public static final ProtoAdapter<Team> ADAPTER = null;
    public static final Parcelable.Creator<Team> CREATOR = null;
    public static final Long DEFAULT_SCORE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.channel.srv.innerpk.RankItem#ADAPTER", label = WireField.Label.REPEATED, tag = 4)
    public final List<RankItem> contri_ranks;

    @WireField(adapter = "biz.UserInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 5)
    public final List<UserInfo> joins;

    @WireField(adapter = "net.ihago.channel.srv.innerpk.PropAction#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<PropAction> prop_actions;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long score;

    @WireField(adapter = "net.ihago.channel.srv.innerpk.Seat#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<Seat> users;

    public static final class Builder extends Message.Builder<Team, Builder> {
        public List<RankItem> contri_ranks;
        public List<UserInfo> joins;
        public List<PropAction> prop_actions;
        public long score;
        public List<Seat> users;

        public Builder() {
            this.users = Internal.newMutableList();
            this.prop_actions = Internal.newMutableList();
            this.contri_ranks = Internal.newMutableList();
            this.joins = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Team build() {
            return new Team(this.users, Long.valueOf(this.score), this.prop_actions, this.contri_ranks, this.joins, super.buildUnknownFields());
        }

        public Builder contri_ranks(List<RankItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.contri_ranks = r1;
            return this;
        }

        public Builder joins(List<UserInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.joins = r1;
            return this;
        }

        public Builder prop_actions(List<PropAction> r1) {
            Internal.checkElementsNotNull(r1);
            this.prop_actions = r1;
            return this;
        }

        public Builder score(Long r3) {
            this.score = r3.longValue();
            return this;
        }

        public Builder users(List<Seat> r1) {
            Internal.checkElementsNotNull(r1);
            this.users = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<Team> r0 = ProtoAdapter.newMessageAdapter(Team.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SCORE = 0L;
    }

    public Team(List<Seat> r8, Long r9, List<PropAction> r10, List<RankItem> r11, List<UserInfo> r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public Team(List<Seat> r2, Long r3, List<PropAction> r4, List<RankItem> r5, List<UserInfo> r6, ByteString r7) {
        super(ADAPTER, r7);
        this.users = Internal.immutableCopyOf("users", r2);
        this.score = r3;
        this.prop_actions = Internal.immutableCopyOf("prop_actions", r4);
        this.contri_ranks = Internal.immutableCopyOf("contri_ranks", r5);
        this.joins = Internal.immutableCopyOf("joins", r6);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Team) == true) goto L8;
        return false;
    L8:
        Team r6 = (Team) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (this.users.equals(r6.users) == false) goto L21;
        if (Internal.equals(this.score, r6.score) == false) goto L21;
        if (this.prop_actions.equals(r6.prop_actions) == false) goto L21;
        if (this.contri_ranks.equals(r6.contri_ranks) == false) goto L21;
        if (this.joins.equals(r6.joins) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = ((unknownFields().hashCode() * 37) + this.users.hashCode()) * 37;
        Long r2 = this.score;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((((((r1 + r3) * 37) + this.prop_actions.hashCode()) * 37) + this.contri_ranks.hashCode()) * 37) + this.joins.hashCode();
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
        r0.users = Internal.copyOf(this.users);
        r0.score = this.score.longValue();
        r0.prop_actions = Internal.copyOf(this.prop_actions);
        r0.contri_ranks = Internal.copyOf(this.contri_ranks);
        r0.joins = Internal.copyOf(this.joins);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
