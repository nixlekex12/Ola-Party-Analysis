package net.ihago.room.api.rrec;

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
public final class GetActiveTabAndModulesRes extends AndroidMessage<GetActiveTabAndModulesRes, Builder> {
    public static final ProtoAdapter<GetActiveTabAndModulesRes> ADAPTER = null;
    public static final Parcelable.Creator<GetActiveTabAndModulesRes> CREATOR = null;
    public static final String DEFAULT_NEW_TABS_JSON = "";
    public static final String DEFAULT_TABS_JSON = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.room.api.rrec.RoomTabItem#ADAPTER", label = WireField.Label.REPEATED, tag = 5)
    public final List<RoomTabItem> chs;

    @WireField(adapter = "net.ihago.room.api.rrec.GameIdsFixed#ADAPTER", label = WireField.Label.REPEATED, tag = 4)
    public final List<GameIdsFixed> game_ids_fixed;

    @WireField(adapter = "net.ihago.room.api.rrec.GetActiveTabAndModulesRes$RoomInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 6)
    public final List<RoomInfo> list;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String new_tabs_json;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String tabs_json;

    public static final class Builder extends Message.Builder<GetActiveTabAndModulesRes, Builder> {
        public List<RoomTabItem> chs;
        public List<GameIdsFixed> game_ids_fixed;
        public List<RoomInfo> list;
        public String new_tabs_json;
        public Result result;
        public String tabs_json;

        public Builder() {
            this.game_ids_fixed = Internal.newMutableList();
            this.chs = Internal.newMutableList();
            this.list = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetActiveTabAndModulesRes build() {
            return new GetActiveTabAndModulesRes(this.result, this.tabs_json, this.new_tabs_json, this.game_ids_fixed, this.chs, this.list, super.buildUnknownFields());
        }

        public Builder chs(List<RoomTabItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.chs = r1;
            return this;
        }

        public Builder game_ids_fixed(List<GameIdsFixed> r1) {
            Internal.checkElementsNotNull(r1);
            this.game_ids_fixed = r1;
            return this;
        }

        public Builder list(List<RoomInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.list = r1;
            return this;
        }

        public Builder new_tabs_json(String r1) {
            this.new_tabs_json = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder tabs_json(String r1) {
            this.tabs_json = r1;
            return this;
        }
    }

    public static final class RoomInfo extends AndroidMessage<RoomInfo, Builder> {
        public static final ProtoAdapter<RoomInfo> ADAPTER = null;
        public static final Parcelable.Creator<RoomInfo> CREATOR = null;
        public static final String DEFAULT_GAMEID = "";
        public static final String DEFAULT_ID = "";
        public static final Long DEFAULT_OWNER = null;
        public static final String DEFAULT_OWNER_COUNTRY = "";
        private static final long serialVersionUID = 0;
        private boolean __isDefaultInstance;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
        public final String gameid;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
        public final String id;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
        public final Long owner;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
        public final String owner_country;

        public static final class Builder extends Message.Builder<RoomInfo, Builder> {
            public String gameid;
            public String id;
            public long owner;
            public String owner_country;

            public Builder() {
            }

            @Override // com.squareup.wire.Message.Builder
            public /* bridge */ /* synthetic */ Message build() {
                return build();
            }

            @Override // com.squareup.wire.Message.Builder
            public RoomInfo build() {
                return new RoomInfo(this.id, Long.valueOf(this.owner), this.gameid, this.owner_country, super.buildUnknownFields());
            }

            public Builder gameid(String r1) {
                this.gameid = r1;
                return this;
            }

            public Builder id(String r1) {
                this.id = r1;
                return this;
            }

            public Builder owner(Long r3) {
                this.owner = r3.longValue();
                return this;
            }

            public Builder owner_country(String r1) {
                this.owner_country = r1;
                return this;
            }
        }

        static {
            ProtoAdapter<RoomInfo> r0 = ProtoAdapter.newMessageAdapter(RoomInfo.class);
            ADAPTER = r0;
            CREATOR = AndroidMessage.newCreator(r0);
            DEFAULT_OWNER = 0L;
        }

        public RoomInfo(String r7, Long r8, String r9, String r10) {
            this(r7, r8, r9, r10, ByteString.EMPTY);
        }

        public RoomInfo(String r2, Long r3, String r4, String r5, ByteString r6) {
            super(ADAPTER, r6);
            this.id = r2;
            this.owner = r3;
            this.gameid = r4;
            this.owner_country = r5;
        }

        public final boolean __isDefaultInstance() {
            return this.__isDefaultInstance;
        }

        public boolean equals(Object r5) {
            if (r5 != this) goto L6;
            return true;
        L6:
            if ((r5 instanceof RoomInfo) == true) goto L8;
            return false;
        L8:
            RoomInfo r6 = (RoomInfo) r5;
            if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
        L19:
            return false;
        L11:
            if (Internal.equals(this.id, r6.id) == false) goto L19;
            if (Internal.equals(this.owner, r6.owner) == false) goto L19;
            if (Internal.equals(this.gameid, r6.gameid) == false) goto L19;
            if (Internal.equals(this.owner_country, r6.owner_country) == false) goto L19;
            return true;
        }

        public int hashCode() {
            int r0 = this.hashCode;
            if (r0 != 0) goto L21;
            int r1 = unknownFields().hashCode() * 37;
            String r2 = this.id;
            int r3 = 0;
            if (r2 == null) goto L7;
            int r4 = r2.hashCode();
        L8:
            int r5 = (r1 + r4) * 37;
            Long r6 = this.owner;
            if (r6 == null) goto L11;
            int r7 = r6.hashCode();
        L12:
            int r8 = (r5 + r7) * 37;
            String r9 = this.gameid;
            if (r9 == null) goto L15;
            int r10 = r9.hashCode();
        L16:
            int r11 = (r8 + r10) * 37;
            String r12 = this.owner_country;
            if (r12 == null) goto L19;
            r3 = r12.hashCode();
        L19:
            int r13 = r11 + r3;
            this.hashCode = r13;
            return r13;
        L15:
            r10 = 0;
            goto L16
        L11:
            r7 = 0;
            goto L12
        L7:
            r4 = 0;
            goto L8
        L21:
            return r0;
        }

        @Override // com.squareup.wire.Message
        public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
            return newBuilder();
        }

        @Override // com.squareup.wire.Message
        public Builder newBuilder() {
            Builder r0 = new Builder();
            r0.id = this.id;
            r0.owner = this.owner.longValue();
            r0.gameid = this.gameid;
            r0.owner_country = this.owner_country;
            r0.addUnknownFields(unknownFields());
            return r0;
        }
    }

    static {
        ProtoAdapter<GetActiveTabAndModulesRes> r0 = ProtoAdapter.newMessageAdapter(GetActiveTabAndModulesRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetActiveTabAndModulesRes(Result r9, String r10, String r11, List<GameIdsFixed> r12, List<RoomTabItem> r13, List<RoomInfo> r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public GetActiveTabAndModulesRes(Result r2, String r3, String r4, List<GameIdsFixed> r5, List<RoomTabItem> r6, List<RoomInfo> r7, ByteString r8) {
        super(ADAPTER, r8);
        this.result = r2;
        this.tabs_json = r3;
        this.new_tabs_json = r4;
        this.game_ids_fixed = Internal.immutableCopyOf("game_ids_fixed", r5);
        this.chs = Internal.immutableCopyOf("chs", r6);
        this.list = Internal.immutableCopyOf("list", r7);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetActiveTabAndModulesRes) == true) goto L8;
        return false;
    L8:
        GetActiveTabAndModulesRes r6 = (GetActiveTabAndModulesRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L23;
        if (Internal.equals(this.tabs_json, r6.tabs_json) == false) goto L23;
        if (Internal.equals(this.new_tabs_json, r6.new_tabs_json) == false) goto L23;
        if (this.game_ids_fixed.equals(r6.game_ids_fixed) == false) goto L23;
        if (this.chs.equals(r6.chs) == false) goto L23;
        if (this.list.equals(r6.list) == false) goto L23;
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
        String r6 = this.tabs_json;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.new_tabs_json;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = ((((((r8 + r3) * 37) + this.game_ids_fixed.hashCode()) * 37) + this.chs.hashCode()) * 37) + this.list.hashCode();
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
        r0.tabs_json = this.tabs_json;
        r0.new_tabs_json = this.new_tabs_json;
        r0.game_ids_fixed = Internal.copyOf(this.game_ids_fixed);
        r0.chs = Internal.copyOf(this.chs);
        r0.list = Internal.copyOf(this.list);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
