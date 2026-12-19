package com.yy.game.main.moudle.gameinfo.data;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.appbase.data.GamePlayInfoDBBean;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.q2;
import com.yy.appbase.unifyconfig.config.r2;
import com.yy.base.env.l;
import com.yy.base.utils.DontProguardClass;
import com.yy.base.utils.r;
import com.yy.framework.core.m;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.game.base.bean.CoinGradeInfo;
import com.yy.hiyo.game.base.bean.GameCategory;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.GameInfoSource;
import com.yy.hiyo.game.base.bean.GamePlayInfo;
import com.yy.hiyo.game.kvomodule.GameInfoModuleData;
import com.yy.hiyo.game.service.callback.u;
import com.yy.hiyo.game.service.callback.v;
import com.yy.hiyo.game.service.callback.w;
import com.yy.hiyo.game.service.callback.x;
import com.yy.hiyo.game.service.i;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.annotation.Nonnull;
import net.ihago.rec.srv.home.CatGameType;
import net.ihago.rec.srv.home.GameItemStatic;
import net.ihago.rec.srv.home.ItemGame;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public class GameInfoService implements i, t {
    private final List<GameInfo> createRoomGameList;
    private final List<GameInfo> createRoomOuterGameList;
    private final List<GameInfo> floatGameInfoList;
    private volatile boolean hasLoadInRoomGameList;
    private volatile boolean hasLoadRoomGameList;
    private final List<GameInfo> inVoiceRoomGameInfoList;
    private final List<GameCategory> mGameCategory;
    private GameInfoDataModel mGameInfoDataModel;
    private final List<GameInfo> mGameInfoList;
    private final List<u> mGameInfoListener;
    private final Object mHomeGameInfoLock;
    private List<w> mImGameInfoCHangedListeners;
    private final List<GameInfo> mImGameInfoList;
    private final List<GameInfo> mNoneModeGameList;
    private x mPkGameInfoChangedListener;
    private final List<GameInfo> mRandomGameInfoList;
    private final List<GameInfo> pkGameInfoList;
    private final List<GameInfo> sameGameInfoList;
    private final List<GameInfo> singleGameInfoList;
    private final List<GameInfo> threeDSceneGameInfoList;
    private final List<GameInfo> voiceRoomGameInfoList;

    class a implements GameInfoModuleData.b {
        private long a;
        private long b;
        final /* synthetic */ GameInfoService c;

        a(GameInfoService r5) {
            this.c = r5;
            long r0 = System.currentTimeMillis();
            this.a = r0;
            this.b = r0 - 604800000;
        }

        @Override // com.yy.hiyo.game.kvomodule.GameInfoModuleData.b
        public boolean a(GamePlayInfoDBBean r9) {
            if (r9.h() != com.yy.appbase.account.b.n()) goto L5;
            boolean r0 = true;
        L7:
            if (this.b <= r9.g()) goto L9;
        L11:
            boolean r10 = false;
        L12:
            if (r0 == false) goto L15;
            if (r10 == false) goto L15;
            return true;
        L15:
            return false;
        L9:
            if (r9.g() > this.a) goto L11;
            r10 = true;
            goto L12
        L5:
            r0 = false;
            goto L7
        }
    }

    class b implements GameInfoModuleData.a {
        final /* synthetic */ v a;
        final /* synthetic */ GameInfoService b;

        b(GameInfoService r1, v r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.game.kvomodule.GameInfoModuleData.a
        public void a(List<GamePlayInfo> r2) {
            v r0 = this.a;
            if (r0 == null) goto L6;
            r0.a(r2);
            return;
        }
    }

    class c implements Runnable {
        final /* synthetic */ GameInfoService a;

        c(GameInfoService r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            GameInfoService.access$000(this.a);
        }
    }

    class d implements Runnable {
        final /* synthetic */ GameInfoSource a;
        final /* synthetic */ List b;
        final /* synthetic */ GameInfoService c;

        d(GameInfoService r1, GameInfoSource r2, List r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator r0 = GameInfoService.access$100(this.c).iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            ((u) r0.next()).j2(this.a, this.b);
            goto L4
        }
    }

    class e implements Runnable {
        final /* synthetic */ u a;
        final /* synthetic */ GameInfoSource b;
        final /* synthetic */ List c;
        final /* synthetic */ GameInfoService d;

        e(GameInfoService r1, u r2, GameInfoSource r3, List r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.j2(this.b, this.c);
        }
    }

    class f implements Runnable {
        final /* synthetic */ GameInfoService a;

        f(GameInfoService r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            GameInfoService.access$300(this.a).a(Collections.unmodifiableList(GameInfoService.access$200(this.a)));
        }
    }

    class g implements Runnable {
        final /* synthetic */ GameInfoService a;

        g(GameInfoService r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.base.utils.filestorage.b.l().D(true, "", "VoiceRoomGameList");
        }
    }

    static /* synthetic */ class h {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[GameInfoSource.values().length];
            a = r0;
            r0[GameInfoSource.HOME.ordinal()] = 1;     // Catch: NoSuchFieldError -> L11
        L18:
            a[GameInfoSource.SINGLE.ordinal()] = 2;     // Catch: NoSuchFieldError -> L12
        L22:
            a[GameInfoSource.SAMESCEEN.ordinal()] = 3;     // Catch: NoSuchFieldError -> L13
        L30:
            a[GameInfoSource.VOICE_ROOM.ordinal()] = 4;     // Catch: NoSuchFieldError -> L14
        L20:
            a[GameInfoSource.IN_VOICE_ROOM.ordinal()] = 5;     // Catch: NoSuchFieldError -> L15
        L24:
            a[GameInfoSource.FLOAT_PLAY.ordinal()] = 6;     // Catch: NoSuchFieldError -> L16
        L26:
            a[GameInfoSource.THREE_D.ordinal()] = 7;     // Catch: NoSuchFieldError -> L17
            return;
        }
    }

    public GameInfoService(m r1) {
        this.mGameInfoList = new CopyOnWriteArrayList();
        this.mImGameInfoList = new CopyOnWriteArrayList();
        this.singleGameInfoList = new CopyOnWriteArrayList();
        this.sameGameInfoList = new CopyOnWriteArrayList();
        this.voiceRoomGameInfoList = new CopyOnWriteArrayList();
        this.floatGameInfoList = new CopyOnWriteArrayList();
        this.inVoiceRoomGameInfoList = new CopyOnWriteArrayList();
        this.createRoomGameList = new CopyOnWriteArrayList();
        this.createRoomOuterGameList = new CopyOnWriteArrayList();
        this.threeDSceneGameInfoList = new CopyOnWriteArrayList();
        this.pkGameInfoList = new CopyOnWriteArrayList();
        this.mImGameInfoCHangedListeners = new ArrayList();
        this.mRandomGameInfoList = new CopyOnWriteArrayList();
        this.mNoneModeGameList = new CopyOnWriteArrayList();
        this.mGameCategory = new CopyOnWriteArrayList();
        this.mGameInfoListener = new CopyOnWriteArrayList();
        this.hasLoadRoomGameList = false;
        this.hasLoadInRoomGameList = false;
        this.mHomeGameInfoLock = new Object();
        this.mGameInfoDataModel = new GameInfoDataModel(this);
        com.yy.base.taskexecutor.u.W(new com.yy.game.main.moudle.gameinfo.data.e(this));
    }

    static /* synthetic */ void access$000(GameInfoService r0) {
        r0.notifyChange();
    }

    static /* synthetic */ List access$100(GameInfoService r0) {
        return r0.mGameInfoListener;
    }

    static /* synthetic */ List access$200(GameInfoService r0) {
        return r0.pkGameInfoList;
    }

    static /* synthetic */ x access$300(GameInfoService r0) {
        return r0.mPkGameInfoChangedListener;
    }

    public static /* synthetic */ void b(GameInfoService r0) {
        r0.lambda$new$0();
    }

    @Nullable
    private GameInfo findGameInfo(String r3, List<GameInfo> r4) {
        Iterator<GameInfo> r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L8;
        GameInfo r0 = r5.next();
        if (TextUtils.equals(r0.gid, r3) == false) goto L4;
        return r0;
    L8:
        return null;
    }

    private GameInfo findGameInfo(List<GameInfo> r4, String r5) {
        if (TextUtils.isEmpty(r5) == false) goto L5;
    L16:
        return null;
    L5:
        if (r.f(r4) == true) goto L16;
        Iterator<GameInfo> r6 = r4.iterator();
    L9:
        if (r6.hasNext() == false) goto L16;
        GameInfo r0 = r6.next();
        if (r0 == null) goto L9;
        if (r5.equals(r0.getGid()) == false) goto L9;
        return r0;
    }

    private /* synthetic */ void lambda$new$0() {
        if (l.P == false) goto L5;
        preloadGameInfos();
    L5:
        z.i().p(com.yy.framework.core.e.g, this);
        z.i().p(com.yy.framework.core.e.q, this);
    }

    private void notifyChange() {
        Iterator<w> r0 = this.mImGameInfoCHangedListeners.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().a(Collections.unmodifiableList(this.mImGameInfoList));
        goto L4
    }

    private void notifyGameInfoChanged(GameInfoSource r2, List<GameInfo> r3) {
        if (r.f(r3) == false) goto L5;
        return;
    L5:
        if (this.mGameInfoListener.isEmpty() == true) goto L10;
        com.yy.base.taskexecutor.u.W(new d(this, r2, new ArrayList(r3)));
        return;
    }

    private void notifyGameInfoChanged(GameInfoSource r2, List<GameInfo> r3, u r4) {
        if (r.f(r3) == true) goto L8;
        if (r4 == null) goto L9;
        com.yy.base.taskexecutor.u.W(new e(this, r4, r2, new ArrayList(r3)));
        return;
    L9:
        return;
    }

    private void notifyImGameInfoChanged() {
        if (r.f(this.mImGameInfoList) == false) goto L5;
        return;
    L5:
        if (this.mImGameInfoCHangedListeners.isEmpty() == false) goto L8;
        return;
    L8:
        if (com.yy.base.taskexecutor.u.O() == false) goto L10;
        notifyChange();
        return;
    L10:
        com.yy.base.taskexecutor.u.W(new c(this));
    }

    private void notifyPkGameInfoListChanged() {
        if (this.mPkGameInfoChangedListener != null) goto L6;
        return;
    L6:
        if (com.yy.base.taskexecutor.u.O() == false) goto L8;
        this.mPkGameInfoChangedListener.a(Collections.unmodifiableList(this.pkGameInfoList));
        return;
    L8:
        com.yy.base.taskexecutor.u.W(new f(this));
    }

    private void resetVoiceGameList() {
        this.hasLoadRoomGameList = false;
        this.hasLoadInRoomGameList = false;
        this.voiceRoomGameInfoList.clear();
        notifyGameInfoChanged(GameInfoSource.VOICE_ROOM, this.voiceRoomGameInfoList);
        this.inVoiceRoomGameInfoList.clear();
        notifyGameInfoChanged(GameInfoSource.IN_VOICE_ROOM, this.inVoiceRoomGameInfoList);
        this.floatGameInfoList.clear();
        notifyGameInfoChanged(GameInfoSource.FLOAT_PLAY, this.floatGameInfoList);
    }

    @Override // com.yy.hiyo.game.service.i
    public void addGameInfoListener(u r2, boolean r3) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r3 == false) goto L7;
        notifyGameInfoChanged(GameInfoSource.HOME, this.mGameInfoList, r2);
        notifyGameInfoChanged(GameInfoSource.SINGLE, this.singleGameInfoList, r2);
        notifyGameInfoChanged(GameInfoSource.SAMESCEEN, this.sameGameInfoList, r2);
        notifyGameInfoChanged(GameInfoSource.VOICE_ROOM, this.voiceRoomGameInfoList, r2);
        notifyGameInfoChanged(GameInfoSource.IN_VOICE_ROOM, this.inVoiceRoomGameInfoList, r2);
        notifyGameInfoChanged(GameInfoSource.FLOAT_PLAY, this.floatGameInfoList, r2);
    L7:
        if (this.mGameInfoListener.contains(r2) == true) goto L10;
        this.mGameInfoListener.add(r2);
        return;
    }

    @Override // com.yy.hiyo.game.service.i
    public void addOrUpdateNoneModeGameInfo(List<GameInfo> r4) {
        if (r.f(r4) == false) goto L6;
        com.yy.base.logger.m.w("GameInfoService", "addOrUpdateGameInfo fail, gameInfo is null or empty", new Object[0]);
        return;
    L6:
        Iterator<GameInfo> r5 = r4.iterator();
    L8:
        if (r5.hasNext() == false) goto L15;
        GameInfo r0 = r5.next();
        GameInfo r1 = getGameInfoByGid(r0.getGid());
        if (r1 == null) goto L11;
        if (r1.getGameMode() != 0) goto L8;
        r1.updateInfo(GameInfo.newBuilder(r0));
        goto L8
    L11:
        this.mNoneModeGameList.add(r0);
        goto L8
    }

    @Override // com.yy.hiyo.game.service.i
    public void addPkGameInfoListener(x r1, boolean r2) {
        this.mPkGameInfoChangedListener = r1;
        if (r1 == null) goto L7;
        if (r2 == false) goto L8;
        r1.a(Collections.unmodifiableList(this.pkGameInfoList));
        return;
    L8:
        return;
    }

    @Override // com.yy.hiyo.game.service.i
    public void deleteGameInfoFile() {
        this.mGameInfoDataModel.h();
    }

    @Override // com.yy.hiyo.game.service.i
    public void fetchHomeGameStatics(boolean r4) {
        com.yy.base.logger.m.l("GameInfoService", "fetchHomeGameStatics force " + r4, new Object[0]);
        this.mGameInfoDataModel.i(r4);
    }

    @Override // com.yy.hiyo.game.service.i
    public GameInfo get3DSceneGameInfoByGid(String r2) {
        return findGameInfo(get3DSceneGameInfoList(), r2);
    }

    @Override // com.yy.hiyo.game.service.i
    public List<GameInfo> get3DSceneGameInfoList() {
        if (r.f(this.threeDSceneGameInfoList) == false) goto L23;
        com.yy.base.logger.m.l("GameInfoService", "get3DSceneGameInfoList threeDSceneGameInfoList is empty", new Object[0]);
        Iterator<GameCategory> r0 = this.mGameCategory.iterator();
    L6:
        if (r0.hasNext() == false) goto L25;
        GameCategory r3 = r0.next();
        if (r3.getCatGameType() != CatGameType.ECGT_3D_SCENE.getValue()) goto L6;
        com.yy.base.logger.m.l("GameInfoService", "get3DSceneGameInfoList start create threeDSceneGameInfoList", new Object[0]);
        Iterator<String> r4 = r3.getGameIds().iterator();
    L11:
        if (r4.hasNext() == false) goto L6;
        String r5 = r4.next();
        GameInfo r6 = findGameInfo(r5, this.inVoiceRoomGameInfoList);
        if (r6 == null) goto L17;
        if (r6.isHide() == true) goto L17;
        this.threeDSceneGameInfoList.add(r6);
    L17:
        com.yy.base.logger.m.l("GameInfoService", r5 + "get3DSceneGameInfoList gameInfo is null or is hide", new Object[0]);
        if (r6 == null) goto L21;
        com.yy.base.logger.m.l("GameInfoService", r5 + "get3DSceneGameInfoList gameInfo is hide" + r6.isHide(), new Object[0]);
    L21:
        if (this.inVoiceRoomGameInfoList.isEmpty() == false) goto L11;
        com.yy.base.logger.m.l("GameInfoService", r5 + "get3DSceneGameInfoList inVoiceRoomGameInfoList isEmpty", new Object[0]);
    L25:
        return this.threeDSceneGameInfoList;
    L23:
        com.yy.base.logger.m.l("GameInfoService", "get3DSceneGameInfoList threeDSceneGameInfoList is not empty", new Object[0]);
        goto L25
    }

    @Override // com.yy.hiyo.game.service.i
    public String getAlgorithmTokenUrlencode() {
        return com.yy.hiyo.gamelist.base.a.a.b();
    }

    @Override // com.yy.hiyo.game.service.i
    @Nonnull
    public List<GameInfo> getAllGameInfoList() {
        ArrayList r0 = new ArrayList();
        r0.addAll(this.mGameInfoList);
        r0.addAll(this.singleGameInfoList);
        return r0;
    }

    @NonNull
    public List<GameInfo> getAllPkGameInfoList() {
        if (r.f(this.pkGameInfoList) == true) goto L7;
        return Collections.unmodifiableList(this.pkGameInfoList);
    L7:
        return Collections.emptyList();
    }

    @Override // com.yy.hiyo.game.service.i
    @Nullable
    public CoinGradeInfo getCoinGradeInfo(@NonNull com.yy.hiyo.game.service.bean.a r4) {
        if ((r4.getExtendValue("coin_grade", null) instanceof CoinGradeInfo) == true) goto L5;
        return null;
    L5:
        return (CoinGradeInfo) r4.getExtendValue("coin_grade", null);
    }

    @Override // com.yy.hiyo.game.service.i
    public List<GameInfo> getCreateRoomGameList() {
        if (r.f(this.createRoomGameList) == false) goto L22;
        Iterator<GameCategory> r0 = this.mGameCategory.iterator();
    L6:
        if (r0.hasNext() == false) goto L22;
        GameCategory r1 = r0.next();
        if (r1.isOutter() == false) goto L6;
        if (r.f(r1.getGameIds()) == true) goto L6;
        Iterator<String> r2 = r1.getGameIds().iterator();
    L13:
        if (r2.hasNext() == false) goto L6;
        GameInfo r3 = findGameInfo(r2.next(), this.inVoiceRoomGameInfoList);
        if (r3 == null) goto L13;
        if (r3.isHide() == true) goto L13;
        if ("dayingjia".equals(r3.gid) == true) goto L13;
        this.createRoomGameList.add(r3);
    L22:
        return this.createRoomGameList;
    }

    @Override // com.yy.hiyo.game.service.i
    public List<GameInfo> getCreateRoomOuterGameList() {
        if (r.f(this.createRoomOuterGameList) == false) goto L11;
        Iterator<GameInfo> r0 = getCreateRoomGameList().iterator();
    L6:
        if (r0.hasNext() == false) goto L11;
        GameInfo r1 = r0.next();
        if (r1.getIsOutterGame() == false) goto L6;
        this.createRoomOuterGameList.add(r1);
    L11:
        return this.createRoomOuterGameList;
    }

    @Override // com.yy.hiyo.game.service.i
    @Nonnull
    public List<GameInfo> getFloatGameInfoList() {
        if (r.f(this.floatGameInfoList) == true) goto L7;
        return Collections.unmodifiableList(this.floatGameInfoList);
    L7:
        return Collections.emptyList();
    }

    @Override // com.yy.hiyo.game.service.i
    @Nullable
    public GameInfo getGameInfoByGid(String r6) {
        int r3 = 0;
        List<GameInfo>[] r1 = {this.mGameInfoList, this.singleGameInfoList, this.sameGameInfoList, this.voiceRoomGameInfoList, this.inVoiceRoomGameInfoList, this.floatGameInfoList, this.mNoneModeGameList, this.threeDSceneGameInfoList};
        GameInfo r2 = null;
    L3:
        if (r3 >= 8) goto L8;
        r2 = findGameInfo(r1[r3], r6);
        if (r2 != null) goto L8;
        r3 = r3 + 1;
    L8:
        return r2;
    }

    @Override // com.yy.hiyo.game.service.i
    @Nullable
    public GameInfo getGameInfoByIdWithType(String r2, GameInfoSource r3) {
        switch(h.a[r3.ordinal()]) {
            case 1: goto L11;
            case 2: goto L10;
            case 3: goto L9;
            case 4: goto L8;
            case 5: goto L7;
            case 6: goto L6;
            case 7: goto L5;
            default: goto L14;
        };
    L5:
        List<GameInfo> r4 = this.threeDSceneGameInfoList;
    L13:
        return findGameInfo(r4, r2);
    L6:
        r4 = this.floatGameInfoList;
        goto L13
    L7:
        r4 = this.inVoiceRoomGameInfoList;
        goto L13
    L8:
        r4 = this.voiceRoomGameInfoList;
        goto L13
    L9:
        r4 = this.sameGameInfoList;
        goto L13
    L10:
        r4 = this.singleGameInfoList;
        goto L13
    L11:
        r4 = this.mGameInfoList;
        goto L13
    L14:
        return getGameInfoByGid(r2);
    }

    @Override // com.yy.hiyo.game.service.i
    public GameInfo getGameInfoByIdWithTypeOrAll(String r1, GameInfoSource r2) {
        GameInfo r3 = getGameInfoByIdWithType(r1, r2);
        if (r3 == null) goto L5;
        return r3;
    L5:
        return getGameInfoByGid(r1);
    }

    @Override // com.yy.hiyo.game.service.i
    @Nullable
    public List<GameInfo> getHomeGameInfoList() {
        if (r.f(this.mGameInfoList) == true) goto L7;
        return Collections.unmodifiableList(this.mGameInfoList);
    L7:
        return Collections.emptyList();
    }

    @Override // com.yy.hiyo.game.service.i
    @Nullable
    public List<GameInfo> getIMGameInfoList() {
        if (r.f(this.mImGameInfoList) == false) goto L5;
        return null;
    L5:
        return Collections.unmodifiableList(this.mImGameInfoList);
    }

    @Override // com.yy.hiyo.game.service.i
    @Nullable
    public void getIMMainGameInfoList(v r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        ((com.yy.hiyo.game.kvomodule.b) com.yy.appbase.kvomodule.e.i(com.yy.hiyo.game.kvomodule.b.class)).l0(new a(this), new b(this, r4));
    }

    @Override // com.yy.hiyo.game.service.i
    @Nonnull
    public List<GameInfo> getInVoiceRoomGameInfoList() {
        if (r.f(this.inVoiceRoomGameInfoList) == true) goto L7;
        return Collections.unmodifiableList(this.inVoiceRoomGameInfoList);
    L7:
        return Collections.emptyList();
    }

    @Override // com.yy.hiyo.game.service.i
    public com.yy.appbase.safelivedata.a<Map<Long, GameItemStatic>> getOriginGameStatic() {
        return this.mGameInfoDataModel.j();
    }

    @Nullable
    public List<GameInfo> getRandomGameInfoList() {
        if (r.f(this.mRandomGameInfoList) == false) goto L5;
        return null;
    L5:
        return Collections.unmodifiableList(this.mRandomGameInfoList);
    }

    @Override // com.yy.hiyo.game.service.i
    public List<GameCategory> getVoiceRoomGameCategory() {
        return this.mGameCategory;
    }

    @Override // com.yy.hiyo.game.service.i
    public GameInfo getVoiceRoomGameInfoByGid(String r2) {
        return findGameInfo(this.voiceRoomGameInfoList, r2);
    }

    @Override // com.yy.hiyo.game.service.i
    @Nonnull
    public List<GameInfo> getVoiceRoomGameInfoList() {
        if (r.f(this.voiceRoomGameInfoList) == true) goto L7;
        return Collections.unmodifiableList(this.voiceRoomGameInfoList);
    L7:
        return Collections.emptyList();
    }

    @Override // com.yy.hiyo.game.service.i
    public boolean hasLoadInRoomGameList() {
        if (this.hasLoadInRoomGameList == false) goto L5;
    L8:
        return true;
    L5:
        if (this.inVoiceRoomGameInfoList.isEmpty() == false) goto L8;
        return false;
    }

    @Override // com.yy.hiyo.game.service.i
    public boolean hasLoadRoomGameList() {
        if (this.hasLoadRoomGameList == false) goto L5;
    L8:
        return true;
    L5:
        if (this.voiceRoomGameInfoList.isEmpty() == false) goto L8;
        return false;
    }

    @Override // com.yy.hiyo.game.service.i
    public boolean isAllGameListReady() {
        return !r.f(this.mGameInfoList);
    }

    @Override // com.yy.hiyo.game.service.i
    public boolean isOftenPlayUser(String r11) {
        com.yy.base.event.kvo.e r0 = com.yy.appbase.kvomodule.e.k(com.yy.hiyo.game.kvomodule.b.class);
        if ((r0 instanceof GameInfoModuleData) == false) goto L38;
        Map<String, GamePlayInfo> r1 = ((GameInfoModuleData) r0).getGameCacheInfo();
        if (TextUtils.isEmpty(r11) == true) goto L39;
        if (r1 == null) goto L40;
        GamePlayInfo r12 = r1.get(r11);
        if (r12 == null) goto L41;
        List<GamePlayInfoDBBean> r13 = r12.getGamePlayList();
        if (r.f(r13) == true) goto L42;
        int r2 = 7;
        int r3 = 15;
        com.yy.appbase.unifyconfig.config.a r4 = UnifyConfig.INSTANCE.getConfigData(BssCode.COMMON_CONFIG);
        if ((r4 instanceof q2) == false) goto L16;
        r2 r5 = ((q2) r4).a();
        if (r5 == null) goto L16;
        r2 = r5.b;
        r3 = r5.c;
    L16:
        Iterator<GamePlayInfoDBBean> r14 = r13.iterator();
        int r6 = 0;
    L18:
        if (r14.hasNext() == false) goto L26;
        GamePlayInfoDBBean r7 = r14.next();
        if (r7 == null) goto L18;
        if ((System.currentTimeMillis() - r7.a()) > ((((r2 * 24) * 60) * 60) * 1000)) goto L18;
        if (r7.h() != com.yy.appbase.account.b.n()) goto L18;
        r6 = r6 + 1;
        goto L18
    L26:
        if (r6 < r3) goto L43;
        return true;
    L43:
        return false;
    L42:
        return false;
    L41:
        return false;
    L40:
        return false;
    L39:
        return false;
    L38:
        return false;
    }

    @Override // com.yy.framework.core.t
    public void notify(y r5) {
        int r6 = r5.a;
        if (r6 != com.yy.framework.core.e.g) goto L8;
        if (com.yy.appbase.account.b.n() <= 0) goto L11;
    L9:
        preloadGameInfos();
        return;
    L11:
        return;
    L8:
        if (r6 == com.yy.framework.core.e.q) goto L9;
    }

    @Override // com.yy.hiyo.game.service.i
    public void onAccountChanged() {
        com.yy.base.logger.m.l("GameInfoService", "onAccountChanged", new Object[0]);
        resetVoiceGameList();
    }

    public void preloadGameInfos() {
        com.yy.base.logger.m.l("GameInfoService", "preloadGameInfos", new Object[0]);
        this.mGameInfoDataModel.m();
    }

    @Override // com.yy.hiyo.game.service.i
    public com.yy.hiyo.game.service.bean.m readGameParam() {
        return this.mGameInfoDataModel.o();
    }

    @Override // com.yy.hiyo.game.service.i
    public void removeGameInfoListener(u r2) {
        if (this.mGameInfoListener.contains(r2) == true) goto L5;
        return;
    L5:
        this.mGameInfoListener.remove(r2);
    }

    @Override // com.yy.hiyo.game.service.i
    public void removePkGameInfoListener() {
        this.mPkGameInfoChangedListener = null;
    }

    @Override // com.yy.hiyo.game.service.i
    public void resetGame() {
        ((com.yy.hiyo.coins.base.g) ServiceManagerProxy.getService(com.yy.hiyo.coins.base.g.class)).resetGame();
        resetVoiceGameList();
        com.yy.base.taskexecutor.u.q(new g(this));
    }

    public void setImGameInfoListener(w r2, boolean r3) {
        this.mImGameInfoCHangedListeners.add(r2);
        if (r2 == null) goto L9;
        if (r3 == true) goto L6;
        return;
    L6:
        if (r.f(this.mImGameInfoList) == true) goto L11;
        r2.a(Collections.unmodifiableList(this.mImGameInfoList));
        return;
    L11:
        return;
    }

    @Override // com.yy.hiyo.game.service.i
    public void setRoomGameLoaded() {
        this.hasLoadRoomGameList = true;
    }

    @Override // com.yy.hiyo.game.service.i
    public void setRoomInGameLoaded() {
        this.hasLoadInRoomGameList = true;
    }

    @Override // com.yy.hiyo.game.service.i
    public void updateHomeGameInfo(List<GameInfo> r6, boolean r7) {
        if (r.f(r6) == false) goto L5;
        return;
    L5:
        Object r0 = this.mHomeGameInfoLock;
        monitor-enter(r0);
        ArrayList r1 = new ArrayList(this.mGameInfoList);     // Catch: Throwable -> L55
        this.mGameInfoList.clear();     // Catch: Throwable -> L55
        if (r7 == false) goto L19;
        ArrayList r8 = new ArrayList(r6.size());     // Catch: Throwable -> L55
        Iterator<GameInfo> r9 = r6.iterator();     // Catch: Throwable -> L55
    L11:
        if (r9.hasNext() == false) goto L17;
        GameInfo r2 = r9.next();     // Catch: Throwable -> L55
        GameInfo r3 = findGameInfo(r1, r2.getGid());     // Catch: Throwable -> L55
        if (r3 == null) goto L15;
        r3.updateInfo(GameInfo.newBuilder(r2));     // Catch: Throwable -> L55
        r2 = r3;
    L15:
        r8.add(r2);     // Catch: Throwable -> L55
        goto L11
    L17:
        if (r8.isEmpty() == true) goto L20;
        this.mGameInfoList.removeAll(r8);     // Catch: Throwable -> L55
        this.mGameInfoList.addAll(r8);     // Catch: Throwable -> L55
    L20:
        notifyGameInfoChanged(GameInfoSource.HOME, this.mGameInfoList);     // Catch: Throwable -> L55
        if (r.f(this.mGameInfoList) == true) goto L53;
        ArrayList r10 = new ArrayList(this.mGameInfoList);     // Catch: Throwable -> L55
        if (this.mImGameInfoList.isEmpty() == false) goto L37;
        this.mImGameInfoList.clear();     // Catch: Throwable -> L55
        Iterator r11 = r10.iterator();     // Catch: Throwable -> L55
    L26:
        if (r11.hasNext() == false) goto L36;
        GameInfo r4 = (GameInfo) r11.next();     // Catch: Throwable -> L55
        if (r4.isHide() == true) goto L26;
        if (r4.getGameMode() == 1) goto L35;
        if (r4.getGameMode() == 4) goto L35;
        if (r4.getGameMode() != 7) goto L26;
    L35:
        this.mImGameInfoList.add(r4);     // Catch: Throwable -> L55
        goto L26
    L36:
        notifyImGameInfoChanged();     // Catch: Throwable -> L55
    L37:
        this.pkGameInfoList.clear();     // Catch: Throwable -> L55
        Iterator r12 = r10.iterator();     // Catch: Throwable -> L55
    L39:
        if (r12.hasNext() == false) goto L45;
        GameInfo r5 = (GameInfo) r12.next();     // Catch: Throwable -> L55
        if (r5 == null) goto L39;
        if (r5.getGameMode() != 1) goto L39;
        this.pkGameInfoList.add(r5);     // Catch: Throwable -> L55
        goto L39
    L45:
        notifyPkGameInfoListChanged();     // Catch: Throwable -> L55
        this.mRandomGameInfoList.clear();     // Catch: Throwable -> L55
        Iterator r13 = r10.iterator();     // Catch: Throwable -> L55
    L47:
        if (r13.hasNext() == false) goto L53;
        GameInfo r14 = (GameInfo) r13.next();     // Catch: Throwable -> L55
        if (r14 == null) goto L47;
        if (r14.isShowForRandRoom() == false) goto L47;
        this.mRandomGameInfoList.add(r14);     // Catch: Throwable -> L55
    L53:
        monitor-exit(r0);     // Catch: Throwable -> L55
        return;
    L19:
        this.mGameInfoList.addAll(r6);     // Catch: Throwable -> L55
    L55:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.hiyo.game.service.i
    public void updateHomeGameInfoDynamicData(Map<Long, ItemGame> r7) {
        if (this.mGameInfoDataModel.r(r7) == false) goto L19;
        Object r0 = this.mHomeGameInfoLock;
        monitor-enter(r0);
        Iterator<GameInfo> r1 = this.mGameInfoList.iterator();     // Catch: Throwable -> L16
    L8:
        if (r1.hasNext() == false) goto L14;
        GameInfo r2 = r1.next();     // Catch: Throwable -> L16
        if (r7.containsKey(Long.valueOf(r2.id)) == false) goto L8;
        if (r7.get(Long.valueOf(r2.id)) == null) goto L8;
        com.yy.game.main.moudle.gameinfo.data.d.a.a(r2, r7.get(Long.valueOf(r2.id)).Dynamic);     // Catch: Throwable -> L16
        goto L8
    L14:
        monitor-exit(r0);     // Catch: Throwable -> L16
        return;
    L16:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.hiyo.game.service.i
    public void updateImGameInfo(List<GameInfo> r2) {
        if (r.f(r2) == true) goto L6;
        this.mImGameInfoList.clear();
        this.mImGameInfoList.addAll(r2);
        notifyImGameInfoChanged();
        return;
    }

    @Override // com.yy.hiyo.game.service.i
    public void updateInVoiceRoomGameInfo(List<GameInfo> r4, List<GameInfo> r5) {
        com.yy.base.logger.m.l("GameInfoService", "updateInVoiceRoomGameInfo list: %d, floatList: %d", new Object[]{Integer.valueOf(r.t(r4)), Integer.valueOf(r.t(r5))});
        if (r4 != null) goto L5;
        return;
    L5:
        this.inVoiceRoomGameInfoList.clear();
        this.inVoiceRoomGameInfoList.addAll(r4);
        this.floatGameInfoList.clear();
        this.floatGameInfoList.addAll(r5);
        notifyGameInfoChanged(GameInfoSource.IN_VOICE_ROOM, this.inVoiceRoomGameInfoList);
        notifyGameInfoChanged(GameInfoSource.FLOAT_PLAY, this.floatGameInfoList);
    }

    @Override // com.yy.hiyo.game.service.i
    public void updateSameScreenGameInfo(List<GameInfo> r4) {
        com.yy.base.logger.m.l("GameInfoService", "updateSameScreenGameInfo list: %s", new Object[]{Integer.valueOf(r.t(r4))});
        if (r.f(r4) == false) goto L5;
        return;
    L5:
        this.sameGameInfoList.clear();
        this.sameGameInfoList.addAll(r4);
        notifyGameInfoChanged(GameInfoSource.SAMESCEEN, this.sameGameInfoList);
    }

    @Override // com.yy.hiyo.game.service.i
    public void updateSingleGameInfo(List<GameInfo> r4) {
        Object[] r0 = new Object[1];
        if (r4 == null) goto L5;
        int r2 = r4.size();
    L6:
        r0[0] = Integer.valueOf(r2);
        com.yy.base.logger.m.l("GameInfoService", "updateSingleGameInfo from %d", r0);
        if (r.f(r4) == true) goto L10;
        this.singleGameInfoList.clear();
        this.singleGameInfoList.addAll(r4);
        notifyGameInfoChanged(GameInfoSource.SINGLE, this.singleGameInfoList);
        return;
    L10:
        return;
    L5:
        r2 = 0;
        goto L6
    }

    @Override // com.yy.hiyo.game.service.i
    public void updateVoiceRoomGameCateInfo(@Nullable List<GameCategory> r2) {
        this.mGameCategory.clear();
        if (r2 == null) goto L6;
        this.mGameCategory.addAll(r2);
        return;
    }

    @Override // com.yy.hiyo.game.service.i
    public void updateVoiceRoomGameInfo(List<GameInfo> r4) {
        com.yy.base.logger.m.l("GameInfoService", "updateVoiceRoomGameInfo list: %d", new Object[]{Integer.valueOf(r.t(r4))});
        if (r4 != null) goto L5;
        return;
    L5:
        this.voiceRoomGameInfoList.clear();
        this.voiceRoomGameInfoList.addAll(r4);
        notifyGameInfoChanged(GameInfoSource.VOICE_ROOM, this.voiceRoomGameInfoList);
    }
}
