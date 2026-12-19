package net.ihago.rec.srv.home;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GameTabInfo extends AndroidMessage<GameTabInfo, Builder> {
    public static final ProtoAdapter<GameTabInfo> ADAPTER = null;
    public static final Parcelable.Creator<GameTabInfo> CREATOR = null;
    public static final String DEFAULT_H5_URL = "";
    public static final String DEFAULT_ICON = "";
    public static final Long DEFAULT_NEW_FLAG_START_TS = null;
    public static final Long DEFAULT_NEW_FLAG_STOP_TS = null;
    public static final Integer DEFAULT_SOURCE = null;
    public static final Long DEFAULT_TAB_ID = null;
    public static final String DEFAULT_TAB_NAME = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 3)
    public final List<String> gids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String h5_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long new_flag_start_ts;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 8)
    public final Long new_flag_stop_ts;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer source;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long tab_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String tab_name;

    public static final class Builder extends Message.Builder<GameTabInfo, Builder> {
        public List<String> gids;
        public String h5_url;
        public String icon;
        public long new_flag_start_ts;
        public long new_flag_stop_ts;
        public int source;
        public long tab_id;
        public String tab_name;

        public Builder() {
            this.gids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GameTabInfo build() {
            return new GameTabInfo(this.tab_name, this.h5_url, this.gids, this.icon, Integer.valueOf(this.source), Long.valueOf(this.tab_id), Long.valueOf(this.new_flag_start_ts), Long.valueOf(this.new_flag_stop_ts), super.buildUnknownFields());
        }

        public Builder gids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.gids = r1;
            return this;
        }

        public Builder h5_url(String r1) {
            this.h5_url = r1;
            return this;
        }

        public Builder icon(String r1) {
            this.icon = r1;
            return this;
        }

        public Builder new_flag_start_ts(Long r3) {
            this.new_flag_start_ts = r3.longValue();
            return this;
        }

        public Builder new_flag_stop_ts(Long r3) {
            this.new_flag_stop_ts = r3.longValue();
            return this;
        }

        public Builder source(Integer r1) {
            this.source = r1.intValue();
            return this;
        }

        public Builder tab_id(Long r3) {
            this.tab_id = r3.longValue();
            return this;
        }

        public Builder tab_name(String r1) {
            this.tab_name = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GameTabInfo> r0 = ProtoAdapter.newMessageAdapter(GameTabInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SOURCE = 0;
        DEFAULT_TAB_ID = 0L;
        DEFAULT_NEW_FLAG_START_TS = 0L;
        DEFAULT_NEW_FLAG_STOP_TS = 0L;
    }

    public GameTabInfo(String r11, String r12, List<String> r13, String r14, Integer r15, Long r16, Long r17, Long r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public GameTabInfo(String r2, String r3, List<String> r4, String r5, Integer r6, Long r7, Long r8, Long r9, ByteString r10) {
        super(ADAPTER, r10);
        this.tab_name = r2;
        this.h5_url = r3;
        this.gids = Internal.immutableCopyOf("gids", r4);
        this.icon = r5;
        this.source = r6;
        this.tab_id = r7;
        this.new_flag_start_ts = r8;
        this.new_flag_stop_ts = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GameTabInfo) == true) goto L8;
        return false;
    L8:
        GameTabInfo r6 = (GameTabInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.tab_name, r6.tab_name) == false) goto L27;
        if (Internal.equals(this.h5_url, r6.h5_url) == false) goto L27;
        if (this.gids.equals(r6.gids) == false) goto L27;
        if (Internal.equals(this.icon, r6.icon) == false) goto L27;
        if (Internal.equals(this.source, r6.source) == false) goto L27;
        if (Internal.equals(this.tab_id, r6.tab_id) == false) goto L27;
        if (Internal.equals(this.new_flag_start_ts, r6.new_flag_start_ts) == false) goto L27;
        if (Internal.equals(this.new_flag_stop_ts, r6.new_flag_stop_ts) == false) goto L27;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.tab_name;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.h5_url;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this.gids.hashCode()) * 37;
        String r9 = this.icon;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.source;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.tab_id;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.new_flag_start_ts;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.new_flag_stop_ts;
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
        r0.tab_name = this.tab_name;
        r0.h5_url = this.h5_url;
        r0.gids = Internal.copyOf(this.gids);
        r0.icon = this.icon;
        r0.source = this.source.intValue();
        r0.tab_id = this.tab_id.longValue();
        r0.new_flag_start_ts = this.new_flag_start_ts.longValue();
        r0.new_flag_stop_ts = this.new_flag_stop_ts.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
