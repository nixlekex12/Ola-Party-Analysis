package com.yy.appbase.data;

import com.inmobi.commons.core.configs.AdConfig;
import com.yy.base.utils.DontProguardClass;
import io.objectbox.annotation.Entity;
import io.objectbox.annotation.Id;
import io.objectbox.annotation.Index;
import io.objectbox.annotation.NameInDb;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
@Entity
public final class UserOnlineDBBean implements b {

    @NameInDb
    @Nullable
    private String channelId;

    @NameInDb
    @Nullable
    private String channelPlugin;

    @NameInDb
    @Nullable
    private String gameId;

    @Id
    @JvmField
    public long id;

    @NameInDb
    private boolean isBackground;

    @NameInDb
    private boolean isInGame;

    @NameInDb
    private boolean isInRoom;

    @NameInDb
    private boolean isOnline;

    @Index
    @JvmField
    public long uid;

    @NameInDb
    private long updateTimestamp;

    public UserOnlineDBBean() {
        this(0, 0, false, false, false, null, false, null, null, 0, 1023, null);
    }

    public UserOnlineDBBean(long r1, long r3, boolean r5, boolean r6, boolean r7, @Nullable String r8, boolean r9, @Nullable String r10, @Nullable String r11, long r12) {
        this.id = r1;
        this.uid = r3;
        this.isOnline = r5;
        this.isBackground = r6;
        this.isInGame = r7;
        this.gameId = r8;
        this.isInRoom = r9;
        this.channelId = r10;
        this.channelPlugin = r11;
        this.updateTimestamp = r12;
    }

    public /* synthetic */ UserOnlineDBBean(long r16, long r18, boolean r20, boolean r21, boolean r22, String r23, boolean r24, String r25, String r26, long r27, int r29, DefaultConstructorMarker r30) {
        long r2 = 0;
        if ((r29 & 1) == 0) goto L5;
        long r4 = 0;
    L7:
        if ((r29 & 2) == 0) goto L9;
        long r6 = 0;
    L10:
        boolean r8 = false;
        if ((r29 & 4) == 0) goto L13;
        boolean r1 = false;
    L15:
        if ((r29 & 8) == 0) goto L17;
        boolean r9 = false;
    L19:
        if ((r29 & 16) == 0) goto L21;
        boolean r10 = false;
    L22:
        String r12 = null;
        if ((r29 & 32) == 0) goto L25;
        String r11 = null;
    L27:
        if ((r29 & 64) != 0) goto L31;
        r8 = r24;
    L31:
        if ((r29 & TJ.FLAG_FORCESSE3) == 0) goto L33;
        String r13 = null;
    L35:
        if ((r29 & 256) != 0) goto L39;
        r12 = r26;
    L39:
        if ((r29 & 512) != 0) goto L42;
        r2 = r27;
    L42:
        this(r4, r6, r1, r9, r10, r11, r8, r13, r12, r2);
        return;
    L33:
        r13 = r25;
        goto L35
    L25:
        r11 = r23;
        goto L27
    L21:
        r10 = r22;
        goto L22
    L17:
        r9 = r21;
        goto L19
    L13:
        r1 = r20;
        goto L15
    L9:
        r6 = r18;
        goto L10
    L5:
        r4 = r16;
        goto L7
    }

    public static /* synthetic */ UserOnlineDBBean copy$default(UserOnlineDBBean r15, long r16, long r18, boolean r20, boolean r21, boolean r22, String r23, boolean r24, String r25, String r26, long r27, int r29, Object r30) {
        if ((r29 & 1) == 0) goto L5;
        long r2 = r15.id;
    L7:
        if ((r29 & 2) == 0) goto L9;
        long r4 = r15.uid;
    L11:
        if ((r29 & 4) == 0) goto L13;
        boolean r6 = r15.isOnline;
    L15:
        if ((r29 & 8) == 0) goto L17;
        boolean r7 = r15.isBackground;
    L19:
        if ((r29 & 16) == 0) goto L21;
        boolean r8 = r15.isInGame;
    L23:
        if ((r29 & 32) == 0) goto L25;
        String r9 = r15.gameId;
    L27:
        if ((r29 & 64) == 0) goto L29;
        boolean r10 = r15.isInRoom;
    L31:
        if ((r29 & TJ.FLAG_FORCESSE3) == 0) goto L33;
        String r11 = r15.channelId;
    L35:
        if ((r29 & 256) == 0) goto L37;
        String r12 = r15.channelPlugin;
    L39:
        if ((r29 & 512) == 0) goto L41;
        long r13 = r15.updateTimestamp;
    L43:
        return r15.copy(r2, r4, r6, r7, r8, r9, r10, r11, r12, r13);
    L41:
        r13 = r27;
        goto L43
    L37:
        r12 = r26;
        goto L39
    L33:
        r11 = r25;
        goto L35
    L29:
        r10 = r24;
        goto L31
    L25:
        r9 = r23;
        goto L27
    L21:
        r8 = r22;
        goto L23
    L17:
        r7 = r21;
        goto L19
    L13:
        r6 = r20;
        goto L15
    L9:
        r4 = r18;
        goto L11
    L5:
        r2 = r16;
        goto L7
    }

    @Override // com.yy.appbase.data.b
    public /* bridge */ /* synthetic */ boolean canDelete() {
        return a.a(this);
    }

    public final long component1() {
        return this.id;
    }

    public final long component10() {
        return this.updateTimestamp;
    }

    public final long component2() {
        return this.uid;
    }

    public final boolean component3() {
        return this.isOnline;
    }

    public final boolean component4() {
        return this.isBackground;
    }

    public final boolean component5() {
        return this.isInGame;
    }

    @Nullable
    public final String component6() {
        return this.gameId;
    }

    public final boolean component7() {
        return this.isInRoom;
    }

    @Nullable
    public final String component8() {
        return this.channelId;
    }

    @Nullable
    public final String component9() {
        return this.channelPlugin;
    }

    @NotNull
    public final UserOnlineDBBean copy(long r16, long r18, boolean r20, boolean r21, boolean r22, @Nullable String r23, boolean r24, @Nullable String r25, @Nullable String r26, long r27) {
        return new UserOnlineDBBean(r16, r18, r20, r21, r22, r23, r24, r25, r26, r27);
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof UserOnlineDBBean) == true) goto L8;
        return false;
    L8:
        UserOnlineDBBean r9 = (UserOnlineDBBean) r8;
        if (this.id == r9.id) goto L12;
        return false;
    L12:
        if (this.uid == r9.uid) goto L15;
        return false;
    L15:
        if (this.isOnline == r9.isOnline) goto L18;
        return false;
    L18:
        if (this.isBackground == r9.isBackground) goto L21;
        return false;
    L21:
        if (this.isInGame == r9.isInGame) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.gameId, r9.gameId) == true) goto L27;
        return false;
    L27:
        if (this.isInRoom == r9.isInRoom) goto L30;
        return false;
    L30:
        if (Intrinsics.c(this.channelId, r9.channelId) == true) goto L33;
        return false;
    L33:
        if (Intrinsics.c(this.channelPlugin, r9.channelPlugin) == true) goto L36;
        return false;
    L36:
        if (this.updateTimestamp == r9.updateTimestamp) goto L38;
        return false;
    L38:
        return true;
    }

    @Nullable
    public final String getChannelId() {
        return this.channelId;
    }

    @Nullable
    public final String getChannelPlugin() {
        return this.channelPlugin;
    }

    @Nullable
    public final String getGameId() {
        return this.gameId;
    }

    @Override // com.yy.appbase.data.b
    public long getId() {
        return this.id;
    }

    @Override // com.yy.appbase.data.b
    @NotNull
    public Object getIndex() {
        return Long.valueOf(this.uid);
    }

    @Override // com.yy.appbase.data.b
    public /* bridge */ /* synthetic */ long getLongIndex() {
        return a.b(this);
    }

    @Override // com.yy.appbase.data.b
    public int getMaxStoreNum() {
        return AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL;
    }

    public final long getUpdateTimestamp() {
        return this.updateTimestamp;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r0v9, types: [int] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v7, types: [int] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public int hashCode() {
        int r0 = ((androidx.privacysandbox.ads.adservices.adselection.b.a(this.id) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.uid)) * 31;
        boolean r1 = this.isOnline;
        ?? r2 = 1;
        ?? r3 = r1;
        if (r1 == false) goto L5;
        r3 = 1;
    L5:
        int r4 = (r0 + r3) * 31;
        boolean r5 = this.isBackground;
        ?? r6 = r5;
        if (r5 == false) goto L8;
        r6 = 1;
    L8:
        int r7 = (r4 + r6) * 31;
        boolean r8 = this.isInGame;
        ?? r9 = r8;
        if (r8 == false) goto L11;
        r9 = 1;
    L11:
        int r10 = (r7 + r9) * 31;
        String r11 = this.gameId;
        int r12 = 0;
        if (r11 != null) goto L14;
        int r13 = 0;
    L15:
        int r14 = (r10 + r13) * 31;
        boolean r15 = this.isInRoom;
        if (r15 == true) goto L19;
        r2 = r15;
    L19:
        int r16 = (r14 + r2) * 31;
        String r17 = this.channelId;
        if (r17 != null) goto L22;
        int r18 = 0;
    L23:
        int r19 = (r16 + r18) * 31;
        String r20 = this.channelPlugin;
        if (r20 == null) goto L28;
        r12 = r20.hashCode();
    L28:
        return ((r19 + r12) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.updateTimestamp);
    L22:
        r18 = r17.hashCode();
        goto L23
    L14:
        r13 = r11.hashCode();
        goto L15
    }

    public final boolean isBackground() {
        return this.isBackground;
    }

    public final boolean isInGame() {
        return this.isInGame;
    }

    public final boolean isInRoom() {
        return this.isInRoom;
    }

    public final boolean isOnline() {
        return this.isOnline;
    }

    public final void setBackground(boolean r1) {
        this.isBackground = r1;
    }

    public final void setChannelId(@Nullable String r1) {
        this.channelId = r1;
    }

    public final void setChannelPlugin(@Nullable String r1) {
        this.channelPlugin = r1;
    }

    public final void setGameId(@Nullable String r1) {
        this.gameId = r1;
    }

    @Override // com.yy.appbase.data.b
    public void setId(long r1) {
        this.id = r1;
    }

    public final void setInGame(boolean r1) {
        this.isInGame = r1;
    }

    public final void setInRoom(boolean r1) {
        this.isInRoom = r1;
    }

    public final void setOnline(boolean r1) {
        this.isOnline = r1;
    }

    public final void setUpdateTimestamp(long r1) {
        this.updateTimestamp = r1;
    }

    @NotNull
    public String toString() {
        return "UserOnlineDBBean(id=" + this.id + ", uid=" + this.uid + ", isOnline=" + this.isOnline + ", isBackground=" + this.isBackground + ", isInGame=" + this.isInGame + ", gameId=" + this.gameId + ", isInRoom=" + this.isInRoom + ", channelId=" + this.channelId + ", channelPlugin=" + this.channelPlugin + ", updateTimestamp=" + this.updateTimestamp + ')';
    }
}
