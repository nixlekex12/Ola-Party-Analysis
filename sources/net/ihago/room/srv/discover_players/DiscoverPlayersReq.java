package net.ihago.room.srv.discover_players;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Page;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class DiscoverPlayersReq extends AndroidMessage<DiscoverPlayersReq, Builder> {
    public static final ProtoAdapter<DiscoverPlayersReq> ADAPTER = null;
    public static final Parcelable.Creator<DiscoverPlayersReq> CREATOR = null;
    public static final Integer DEFAULT_MAX_AGE = null;
    public static final Integer DEFAULT_MIN_AGE = null;
    public static final Boolean DEFAULT_NEARBY = null;
    public static final Boolean DEFAULT_REFRESH = null;
    public static final Long DEFAULT_SEX = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 6)
    public final List<String> game_ids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer max_age;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer min_age;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean nearby;

    @WireField(adapter = "common.Page#ADAPTER", tag = 5)
    public final Page page;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 7)
    public final Boolean refresh;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long sex;

    public static final class Builder extends Message.Builder<DiscoverPlayersReq, Builder> {
        public List<String> game_ids;
        public int max_age;
        public int min_age;
        public boolean nearby;
        public Page page;
        public boolean refresh;
        public long sex;

        public Builder() {
            this.game_ids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public DiscoverPlayersReq build() {
            return new DiscoverPlayersReq(Long.valueOf(this.sex), Integer.valueOf(this.min_age), Integer.valueOf(this.max_age), Boolean.valueOf(this.nearby), this.page, this.game_ids, Boolean.valueOf(this.refresh), super.buildUnknownFields());
        }

        public Builder game_ids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.game_ids = r1;
            return this;
        }

        public Builder max_age(Integer r1) {
            this.max_age = r1.intValue();
            return this;
        }

        public Builder min_age(Integer r1) {
            this.min_age = r1.intValue();
            return this;
        }

        public Builder nearby(Boolean r1) {
            this.nearby = r1.booleanValue();
            return this;
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }

        public Builder refresh(Boolean r1) {
            this.refresh = r1.booleanValue();
            return this;
        }

        public Builder sex(Long r3) {
            this.sex = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<DiscoverPlayersReq> r0 = ProtoAdapter.newMessageAdapter(DiscoverPlayersReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SEX = 0L;
        DEFAULT_MIN_AGE = 0;
        DEFAULT_MAX_AGE = 0;
        Boolean r1 = Boolean.FALSE;
        DEFAULT_NEARBY = r1;
        DEFAULT_REFRESH = r1;
    }

    public DiscoverPlayersReq(Long r10, Integer r11, Integer r12, Boolean r13, Page r14, List<String> r15, Boolean r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public DiscoverPlayersReq(Long r2, Integer r3, Integer r4, Boolean r5, Page r6, List<String> r7, Boolean r8, ByteString r9) {
        super(ADAPTER, r9);
        this.sex = r2;
        this.min_age = r3;
        this.max_age = r4;
        this.nearby = r5;
        this.page = r6;
        this.game_ids = Internal.immutableCopyOf("game_ids", r7);
        this.refresh = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof DiscoverPlayersReq) == true) goto L8;
        return false;
    L8:
        DiscoverPlayersReq r6 = (DiscoverPlayersReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.sex, r6.sex) == false) goto L25;
        if (Internal.equals(this.min_age, r6.min_age) == false) goto L25;
        if (Internal.equals(this.max_age, r6.max_age) == false) goto L25;
        if (Internal.equals(this.nearby, r6.nearby) == false) goto L25;
        if (Internal.equals(this.page, r6.page) == false) goto L25;
        if (this.game_ids.equals(r6.game_ids) == false) goto L25;
        if (Internal.equals(this.refresh, r6.refresh) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.sex;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.min_age;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.max_age;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.nearby;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Page r15 = this.page;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (((r14 + r16) * 37) + this.game_ids.hashCode()) * 37;
        Boolean r18 = this.refresh;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = r17 + r3;
        this.hashCode = r19;
        return r19;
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
    L29:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.sex = this.sex.longValue();
        r0.min_age = this.min_age.intValue();
        r0.max_age = this.max_age.intValue();
        r0.nearby = this.nearby.booleanValue();
        r0.page = this.page;
        r0.game_ids = Internal.copyOf(this.game_ids);
        r0.refresh = this.refresh.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
