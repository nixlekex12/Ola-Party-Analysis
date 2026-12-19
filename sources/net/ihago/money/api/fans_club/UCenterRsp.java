package net.ihago.money.api.fans_club;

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
public final class UCenterRsp extends AndroidMessage<UCenterRsp, Builder> {
    public static final ProtoAdapter<UCenterRsp> ADAPTER = null;
    public static final Parcelable.Creator<UCenterRsp> CREATOR = null;
    public static final Boolean DEFAULT_IS_ALLOW_TO_CREATE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean is_allow_to_create;

    @WireField(adapter = "net.ihago.money.api.fans_club.UCenterRsp$ClubItem#ADAPTER", label = WireField.Label.REPEATED, tag = 4)
    public final List<ClubItem> joined;

    @WireField(adapter = "net.ihago.money.api.fans_club.UCenterRsp$ClubItem#ADAPTER", tag = 3)
    public final ClubItem mine;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<UCenterRsp, Builder> {
        public boolean is_allow_to_create;
        public List<ClubItem> joined;
        public ClubItem mine;
        public Result result;

        public Builder() {
            this.joined = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UCenterRsp build() {
            return new UCenterRsp(this.result, Boolean.valueOf(this.is_allow_to_create), this.mine, this.joined, super.buildUnknownFields());
        }

        public Builder is_allow_to_create(Boolean r1) {
            this.is_allow_to_create = r1.booleanValue();
            return this;
        }

        public Builder joined(List<ClubItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.joined = r1;
            return this;
        }

        public Builder mine(ClubItem r1) {
            this.mine = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    public static final class ClubItem extends AndroidMessage<ClubItem, Builder> {
        public static final ProtoAdapter<ClubItem> ADAPTER = null;
        public static final Parcelable.Creator<ClubItem> CREATOR = null;
        public static final Integer DEFAULT_LV = null;
        private static final long serialVersionUID = 0;
        private boolean __isDefaultInstance;

        @WireField(adapter = "net.ihago.money.api.fans_club.Club#ADAPTER", tag = 2)
        public final Club club;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT32", tag = 1)
        public final Integer lv;

        /* JADX INFO: renamed from: me, reason: collision with root package name */
        @WireField(adapter = "net.ihago.money.api.fans_club.Fans#ADAPTER", tag = 3)
        public final Fans f1027me;

        public static final class Builder extends Message.Builder<ClubItem, Builder> {
            public Club club;
            public int lv;

            /* JADX INFO: renamed from: me, reason: collision with root package name */
            public Fans f1028me;

            public Builder() {
            }

            @Override // com.squareup.wire.Message.Builder
            public /* bridge */ /* synthetic */ Message build() {
                return build();
            }

            @Override // com.squareup.wire.Message.Builder
            public ClubItem build() {
                return new ClubItem(Integer.valueOf(this.lv), this.club, this.f1028me, super.buildUnknownFields());
            }

            public Builder club(Club r1) {
                this.club = r1;
                return this;
            }

            public Builder lv(Integer r1) {
                this.lv = r1.intValue();
                return this;
            }

            public Builder me(Fans r1) {
                this.f1028me = r1;
                return this;
            }
        }

        static {
            ProtoAdapter<ClubItem> r0 = ProtoAdapter.newMessageAdapter(ClubItem.class);
            ADAPTER = r0;
            CREATOR = AndroidMessage.newCreator(r0);
            DEFAULT_LV = 0;
        }

        public ClubItem(Integer r2, Club r3, Fans r4) {
            this(r2, r3, r4, ByteString.EMPTY);
        }

        public ClubItem(Integer r2, Club r3, Fans r4, ByteString r5) {
            super(ADAPTER, r5);
            this.lv = r2;
            this.club = r3;
            this.f1027me = r4;
        }

        public final boolean __isDefaultInstance() {
            return this.__isDefaultInstance;
        }

        public boolean equals(Object r5) {
            if (r5 != this) goto L6;
            return true;
        L6:
            if ((r5 instanceof ClubItem) == true) goto L8;
            return false;
        L8:
            ClubItem r6 = (ClubItem) r5;
            if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
        L17:
            return false;
        L11:
            if (Internal.equals(this.lv, r6.lv) == false) goto L17;
            if (Internal.equals(this.club, r6.club) == false) goto L17;
            if (Internal.equals(this.f1027me, r6.f1027me) == false) goto L17;
            return true;
        }

        public int hashCode() {
            int r0 = this.hashCode;
            if (r0 != 0) goto L17;
            int r1 = unknownFields().hashCode() * 37;
            Integer r2 = this.lv;
            int r3 = 0;
            if (r2 == null) goto L7;
            int r4 = r2.hashCode();
        L8:
            int r5 = (r1 + r4) * 37;
            Club r6 = this.club;
            if (r6 == null) goto L11;
            int r7 = r6.hashCode();
        L12:
            int r8 = (r5 + r7) * 37;
            Fans r9 = this.f1027me;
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
            r0.lv = this.lv.intValue();
            r0.club = this.club;
            r0.f1028me = this.f1027me;
            r0.addUnknownFields(unknownFields());
            return r0;
        }
    }

    static {
        ProtoAdapter<UCenterRsp> r0 = ProtoAdapter.newMessageAdapter(UCenterRsp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_IS_ALLOW_TO_CREATE = Boolean.FALSE;
    }

    public UCenterRsp(Result r7, Boolean r8, ClubItem r9, List<ClubItem> r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public UCenterRsp(Result r2, Boolean r3, ClubItem r4, List<ClubItem> r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.is_allow_to_create = r3;
        this.mine = r4;
        this.joined = Internal.immutableCopyOf("joined", r5);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UCenterRsp) == true) goto L8;
        return false;
    L8:
        UCenterRsp r6 = (UCenterRsp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (Internal.equals(this.is_allow_to_create, r6.is_allow_to_create) == false) goto L19;
        if (Internal.equals(this.mine, r6.mine) == false) goto L19;
        if (this.joined.equals(r6.joined) == false) goto L19;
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
        Boolean r6 = this.is_allow_to_create;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        ClubItem r9 = this.mine;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = ((r8 + r3) * 37) + this.joined.hashCode();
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
        r0.is_allow_to_create = this.is_allow_to_create.booleanValue();
        r0.mine = this.mine;
        r0.joined = Internal.copyOf(this.joined);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
