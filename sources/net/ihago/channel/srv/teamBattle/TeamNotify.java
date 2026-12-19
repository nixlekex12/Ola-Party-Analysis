package net.ihago.channel.srv.teamBattle;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Header;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class TeamNotify extends AndroidMessage<TeamNotify, Builder> {
    public static final ProtoAdapter<TeamNotify> ADAPTER = null;
    public static final Parcelable.Creator<TeamNotify> CREATOR = null;
    public static final Uri DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _uri_value;

    @WireField(adapter = "net.ihago.channel.srv.teamBattle.ExitPage#ADAPTER", tag = 7)
    public final ExitPage exitPage;

    @WireField(adapter = "net.ihago.channel.srv.teamBattle.GameMatch#ADAPTER", tag = 3)
    public final GameMatch gameMatch;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "net.ihago.channel.srv.teamBattle.LabelTips#ADAPTER", tag = 5)
    public final LabelTips labelTips;

    @WireField(adapter = "net.ihago.channel.srv.teamBattle.TeamListUpdate#ADAPTER", tag = 4)
    public final TeamListUpdate teamListUpdate;

    @WireField(adapter = "net.ihago.channel.srv.teamBattle.TeamNumUpdate#ADAPTER", tag = 6)
    public final TeamNumUpdate teamNumUpdate;

    @WireField(adapter = "net.ihago.channel.srv.teamBattle.Uri#ADAPTER", tag = 2)
    public final Uri uri;

    public static final class Builder extends Message.Builder<TeamNotify, Builder> {
        private int _uri_value;
        public ExitPage exitPage;
        public GameMatch gameMatch;
        public Header header;
        public LabelTips labelTips;
        public TeamListUpdate teamListUpdate;
        public TeamNumUpdate teamNumUpdate;
        public Uri uri;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._uri_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public TeamNotify build() {
            return new TeamNotify(this.header, this.uri, this._uri_value, this.gameMatch, this.teamListUpdate, this.labelTips, this.teamNumUpdate, this.exitPage, super.buildUnknownFields());
        }

        public Builder exitPage(ExitPage r1) {
            this.exitPage = r1;
            return this;
        }

        public Builder gameMatch(GameMatch r1) {
            this.gameMatch = r1;
            return this;
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder labelTips(LabelTips r1) {
            this.labelTips = r1;
            return this;
        }

        public Builder teamListUpdate(TeamListUpdate r1) {
            this.teamListUpdate = r1;
            return this;
        }

        public Builder teamNumUpdate(TeamNumUpdate r1) {
            this.teamNumUpdate = r1;
            return this;
        }

        public Builder uri(Uri r2) {
            this.uri = r2;
            if (r2 == Uri.UNRECOGNIZED) goto L5;
            this._uri_value = r2.getValue();
        L5:
            return this;
        }
    }

    static {
        ProtoAdapter<TeamNotify> r0 = ProtoAdapter.newMessageAdapter(TeamNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = Uri.UriNone;
    }

    public TeamNotify(Header r11, Uri r12, int r13, GameMatch r14, TeamListUpdate r15, LabelTips r16, TeamNumUpdate r17, ExitPage r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public TeamNotify(Header r2, Uri r3, int r4, GameMatch r5, TeamListUpdate r6, LabelTips r7, TeamNumUpdate r8, ExitPage r9, ByteString r10) {
        super(ADAPTER, r10);
        DEFAULT_URI.getValue();
        this.header = r2;
        this.uri = r3;
        this._uri_value = r4;
        this.gameMatch = r5;
        this.teamListUpdate = r6;
        this.labelTips = r7;
        this.teamNumUpdate = r8;
        this.exitPage = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof TeamNotify) == true) goto L8;
        return false;
    L8:
        TeamNotify r6 = (TeamNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L27;
        if (Internal.equals(this.uri, r6.uri) == false) goto L27;
        if (Internal.equals(Integer.valueOf(this._uri_value), Integer.valueOf(r6._uri_value)) == false) goto L27;
        if (Internal.equals(this.gameMatch, r6.gameMatch) == false) goto L27;
        if (Internal.equals(this.teamListUpdate, r6.teamListUpdate) == false) goto L27;
        if (Internal.equals(this.labelTips, r6.labelTips) == false) goto L27;
        if (Internal.equals(this.teamNumUpdate, r6.teamNumUpdate) == false) goto L27;
        if (Internal.equals(this.exitPage, r6.exitPage) == false) goto L27;
        return true;
    }

    public final int getUriValue() {
        return this._uri_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        Header r2 = this.header;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Uri r6 = this.uri;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this._uri_value) * 37;
        GameMatch r9 = this.gameMatch;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        TeamListUpdate r12 = this.teamListUpdate;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        LabelTips r15 = this.labelTips;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        TeamNumUpdate r18 = this.teamNumUpdate;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        ExitPage r21 = this.exitPage;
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
        r0.header = this.header;
        r0.uri = this.uri;
        Builder.access$002(r0, this._uri_value);
        r0.gameMatch = this.gameMatch;
        r0.teamListUpdate = this.teamListUpdate;
        r0.labelTips = this.labelTips;
        r0.teamNumUpdate = this.teamNumUpdate;
        r0.exitPage = this.exitPage;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
