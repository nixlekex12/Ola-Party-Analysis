package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GameIdsFixed extends AndroidMessage<GameIdsFixed, Builder> {
    public static final ProtoAdapter<GameIdsFixed> ADAPTER = null;
    public static final Parcelable.Creator<GameIdsFixed> CREATOR = null;
    public static final Long DEFAULT_END_TIME = null;
    public static final Long DEFAULT_LOCATION = null;
    public static final Long DEFAULT_START_TIME = null;
    public static final Long DEFAULT_TAB_ID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 2)
    public final List<String> appnames;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 4)
    public final List<String> countries;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long end_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 1)
    public final List<String> gids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long location;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long start_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long tab_id;

    public static final class Builder extends Message.Builder<GameIdsFixed, Builder> {
        public List<String> appnames;
        public List<String> countries;
        public long end_time;
        public List<String> gids;
        public long location;
        public long start_time;
        public long tab_id;

        public Builder() {
            this.gids = Internal.newMutableList();
            this.appnames = Internal.newMutableList();
            this.countries = Internal.newMutableList();
        }

        public Builder appnames(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.appnames = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GameIdsFixed build() {
            return new GameIdsFixed(this.gids, this.appnames, Long.valueOf(this.location), this.countries, Long.valueOf(this.start_time), Long.valueOf(this.end_time), Long.valueOf(this.tab_id), super.buildUnknownFields());
        }

        public Builder countries(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.countries = r1;
            return this;
        }

        public Builder end_time(Long r3) {
            this.end_time = r3.longValue();
            return this;
        }

        public Builder gids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.gids = r1;
            return this;
        }

        public Builder location(Long r3) {
            this.location = r3.longValue();
            return this;
        }

        public Builder start_time(Long r3) {
            this.start_time = r3.longValue();
            return this;
        }

        public Builder tab_id(Long r3) {
            this.tab_id = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GameIdsFixed> r0 = ProtoAdapter.newMessageAdapter(GameIdsFixed.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LOCATION = 0L;
        DEFAULT_START_TIME = 0L;
        DEFAULT_END_TIME = 0L;
        DEFAULT_TAB_ID = 0L;
    }

    public GameIdsFixed(List<String> r10, List<String> r11, Long r12, List<String> r13, Long r14, Long r15, Long r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public GameIdsFixed(List<String> r2, List<String> r3, Long r4, List<String> r5, Long r6, Long r7, Long r8, ByteString r9) {
        super(ADAPTER, r9);
        this.gids = Internal.immutableCopyOf("gids", r2);
        this.appnames = Internal.immutableCopyOf("appnames", r3);
        this.location = r4;
        this.countries = Internal.immutableCopyOf("countries", r5);
        this.start_time = r6;
        this.end_time = r7;
        this.tab_id = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GameIdsFixed) == true) goto L8;
        return false;
    L8:
        GameIdsFixed r6 = (GameIdsFixed) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (this.gids.equals(r6.gids) == false) goto L25;
        if (this.appnames.equals(r6.appnames) == false) goto L25;
        if (Internal.equals(this.location, r6.location) == false) goto L25;
        if (this.countries.equals(r6.countries) == false) goto L25;
        if (Internal.equals(this.start_time, r6.start_time) == false) goto L25;
        if (Internal.equals(this.end_time, r6.end_time) == false) goto L25;
        if (Internal.equals(this.tab_id, r6.tab_id) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = ((((unknownFields().hashCode() * 37) + this.gids.hashCode()) * 37) + this.appnames.hashCode()) * 37;
        Long r2 = this.location;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.countries.hashCode()) * 37;
        Long r6 = this.start_time;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.end_time;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.tab_id;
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
        r0.gids = Internal.copyOf(this.gids);
        r0.appnames = Internal.copyOf(this.appnames);
        r0.location = this.location.longValue();
        r0.countries = Internal.copyOf(this.countries);
        r0.start_time = this.start_time.longValue();
        r0.end_time = this.end_time.longValue();
        r0.tab_id = this.tab_id.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
