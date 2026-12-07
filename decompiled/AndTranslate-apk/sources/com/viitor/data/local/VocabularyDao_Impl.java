package com.viitor.data.local;

import android.database.Cursor;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;

/* compiled from: VocabularyDao_Impl.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0005\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0096@¢\u0006\u0002\u0010\u000fJ\u0014\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00120\u0011H\u0016J\u0014\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00120\u0011H\u0016J\u0016\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0007H\u0096@¢\u0006\u0002\u0010\u0016J.\u0010\u0017\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u000eH\u0096@¢\u0006\u0002\u0010\u001cR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/viitor/data/local/VocabularyDao_Impl;", "Lcom/viitor/data/local/VocabularyDao;", "__db", "Landroidx/room/RoomDatabase;", "(Landroidx/room/RoomDatabase;)V", "__insertionAdapterOfVocabularyEntity", "Landroidx/room/EntityInsertionAdapter;", "Lcom/viitor/data/local/VocabularyEntity;", "__preparedStmtOfDeleteWord", "Landroidx/room/SharedSQLiteStatement;", "__preparedStmtOfUpdateReviewProgress", "deleteWord", "", "id", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllWords", "Lkotlinx/coroutines/flow/Flow;", "", "getWordsForReview", "insertWord", "entity", "(Lcom/viitor/data/local/VocabularyEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateReviewProgress", "nextReviewAt", "", "wrongCount", "intervalDays", "(IJIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "android_debug"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes12.dex */
public final class VocabularyDao_Impl implements VocabularyDao {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final RoomDatabase __db;
    private final EntityInsertionAdapter<VocabularyEntity> __insertionAdapterOfVocabularyEntity;
    private final SharedSQLiteStatement __preparedStmtOfDeleteWord;
    private final SharedSQLiteStatement __preparedStmtOfUpdateReviewProgress;

    @JvmStatic
    public static final List<Class<?>> getRequiredConverters() {
        return INSTANCE.getRequiredConverters();
    }

    public VocabularyDao_Impl(RoomDatabase __db) {
        Intrinsics.checkNotNullParameter(__db, "__db");
        this.__db = __db;
        this.__insertionAdapterOfVocabularyEntity = new EntityInsertionAdapter<VocabularyEntity>(__db) { // from class: com.viitor.data.local.VocabularyDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `vocabulary_vault` (`id`,`word`,`tras2layer`,`origin1layer`,`anchorTimeMs`,`videoId`,`timestamp`,`source`,`nextReviewAt`,`wrongCount`,`reviewIntervalDays`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityInsertionAdapter
            public void bind(SupportSQLiteStatement statement, VocabularyEntity entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                statement.bindLong(1, entity.getId());
                statement.bindString(2, entity.getWord());
                String _tmpTras2layer = entity.getTras2layer();
                if (_tmpTras2layer == null) {
                    statement.bindNull(3);
                } else {
                    statement.bindString(3, _tmpTras2layer);
                }
                String _tmpOrigin1layer = entity.getOrigin1layer();
                if (_tmpOrigin1layer == null) {
                    statement.bindNull(4);
                } else {
                    statement.bindString(4, _tmpOrigin1layer);
                }
                statement.bindLong(5, entity.getAnchorTimeMs());
                String _tmpVideoId = entity.getVideoId();
                if (_tmpVideoId == null) {
                    statement.bindNull(6);
                } else {
                    statement.bindString(6, _tmpVideoId);
                }
                statement.bindLong(7, entity.getTimestamp());
                statement.bindString(8, entity.getSource());
                statement.bindLong(9, entity.getNextReviewAt());
                statement.bindLong(10, entity.getWrongCount());
                statement.bindLong(11, entity.getReviewIntervalDays());
            }
        };
        this.__preparedStmtOfUpdateReviewProgress = new SharedSQLiteStatement(__db) { // from class: com.viitor.data.local.VocabularyDao_Impl.2
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE vocabulary_vault SET nextReviewAt = ?, wrongCount = ?, reviewIntervalDays = ? WHERE id = ?";
            }
        };
        this.__preparedStmtOfDeleteWord = new SharedSQLiteStatement(__db) { // from class: com.viitor.data.local.VocabularyDao_Impl.3
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM vocabulary_vault WHERE id = ?";
            }
        };
    }

    @Override // com.viitor.data.local.VocabularyDao
    public Object insertWord(final VocabularyEntity entity, Continuation<? super Unit> continuation) {
        Object execute = CoroutinesRoom.INSTANCE.execute(this.__db, true, new Callable<Unit>() { // from class: com.viitor.data.local.VocabularyDao_Impl$insertWord$2
            @Override // java.util.concurrent.Callable
            public /* bridge */ /* synthetic */ Unit call() {
                call2();
                return Unit.INSTANCE;
            }

            @Override // java.util.concurrent.Callable
            /* renamed from: call, reason: avoid collision after fix types in other method */
            public void call2() {
                RoomDatabase roomDatabase;
                RoomDatabase roomDatabase2;
                EntityInsertionAdapter entityInsertionAdapter;
                RoomDatabase roomDatabase3;
                roomDatabase = VocabularyDao_Impl.this.__db;
                roomDatabase.beginTransaction();
                try {
                    entityInsertionAdapter = VocabularyDao_Impl.this.__insertionAdapterOfVocabularyEntity;
                    entityInsertionAdapter.insert((EntityInsertionAdapter) entity);
                    roomDatabase3 = VocabularyDao_Impl.this.__db;
                    roomDatabase3.setTransactionSuccessful();
                } finally {
                    roomDatabase2 = VocabularyDao_Impl.this.__db;
                    roomDatabase2.endTransaction();
                }
            }
        }, continuation);
        return execute == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? execute : Unit.INSTANCE;
    }

    @Override // com.viitor.data.local.VocabularyDao
    public Object updateReviewProgress(final int id, final long nextReviewAt, final int wrongCount, final int intervalDays, Continuation<? super Unit> continuation) {
        Object execute = CoroutinesRoom.INSTANCE.execute(this.__db, true, new Callable<Unit>() { // from class: com.viitor.data.local.VocabularyDao_Impl$updateReviewProgress$2
            @Override // java.util.concurrent.Callable
            public /* bridge */ /* synthetic */ Unit call() {
                call2();
                return Unit.INSTANCE;
            }

            @Override // java.util.concurrent.Callable
            /* renamed from: call, reason: avoid collision after fix types in other method */
            public void call2() {
                SharedSQLiteStatement sharedSQLiteStatement;
                SharedSQLiteStatement sharedSQLiteStatement2;
                RoomDatabase roomDatabase;
                RoomDatabase roomDatabase2;
                RoomDatabase roomDatabase3;
                sharedSQLiteStatement = VocabularyDao_Impl.this.__preparedStmtOfUpdateReviewProgress;
                SupportSQLiteStatement _stmt = sharedSQLiteStatement.acquire();
                _stmt.bindLong(1, nextReviewAt);
                _stmt.bindLong(2, wrongCount);
                _stmt.bindLong(3, intervalDays);
                _stmt.bindLong(4, id);
                try {
                    roomDatabase = VocabularyDao_Impl.this.__db;
                    roomDatabase.beginTransaction();
                    try {
                        _stmt.executeUpdateDelete();
                        roomDatabase3 = VocabularyDao_Impl.this.__db;
                        roomDatabase3.setTransactionSuccessful();
                    } finally {
                        roomDatabase2 = VocabularyDao_Impl.this.__db;
                        roomDatabase2.endTransaction();
                    }
                } finally {
                    sharedSQLiteStatement2 = VocabularyDao_Impl.this.__preparedStmtOfUpdateReviewProgress;
                    sharedSQLiteStatement2.release(_stmt);
                }
            }
        }, continuation);
        return execute == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? execute : Unit.INSTANCE;
    }

    @Override // com.viitor.data.local.VocabularyDao
    public Object deleteWord(final int id, Continuation<? super Unit> continuation) {
        Object execute = CoroutinesRoom.INSTANCE.execute(this.__db, true, new Callable<Unit>() { // from class: com.viitor.data.local.VocabularyDao_Impl$deleteWord$2
            @Override // java.util.concurrent.Callable
            public /* bridge */ /* synthetic */ Unit call() {
                call2();
                return Unit.INSTANCE;
            }

            @Override // java.util.concurrent.Callable
            /* renamed from: call, reason: avoid collision after fix types in other method */
            public void call2() {
                SharedSQLiteStatement sharedSQLiteStatement;
                SharedSQLiteStatement sharedSQLiteStatement2;
                RoomDatabase roomDatabase;
                RoomDatabase roomDatabase2;
                RoomDatabase roomDatabase3;
                sharedSQLiteStatement = VocabularyDao_Impl.this.__preparedStmtOfDeleteWord;
                SupportSQLiteStatement _stmt = sharedSQLiteStatement.acquire();
                _stmt.bindLong(1, id);
                try {
                    roomDatabase = VocabularyDao_Impl.this.__db;
                    roomDatabase.beginTransaction();
                    try {
                        _stmt.executeUpdateDelete();
                        roomDatabase3 = VocabularyDao_Impl.this.__db;
                        roomDatabase3.setTransactionSuccessful();
                    } finally {
                        roomDatabase2 = VocabularyDao_Impl.this.__db;
                        roomDatabase2.endTransaction();
                    }
                } finally {
                    sharedSQLiteStatement2 = VocabularyDao_Impl.this.__preparedStmtOfDeleteWord;
                    sharedSQLiteStatement2.release(_stmt);
                }
            }
        }, continuation);
        return execute == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? execute : Unit.INSTANCE;
    }

    @Override // com.viitor.data.local.VocabularyDao
    public Flow<List<VocabularyEntity>> getAllWords() {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.INSTANCE.acquire("SELECT * FROM vocabulary_vault ORDER BY timestamp DESC", 0);
        return CoroutinesRoom.INSTANCE.createFlow(this.__db, false, new String[]{"vocabulary_vault"}, new Callable<List<? extends VocabularyEntity>>() { // from class: com.viitor.data.local.VocabularyDao_Impl$getAllWords$1
            @Override // java.util.concurrent.Callable
            public List<? extends VocabularyEntity> call() {
                RoomDatabase roomDatabase;
                String _tmpTras2layer;
                String _tmpOrigin1layer;
                String _tmpVideoId;
                roomDatabase = VocabularyDao_Impl.this.__db;
                Cursor _cursor = DBUtil.query(roomDatabase, _statement, false, null);
                try {
                    int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
                    int _cursorIndexOfWord = CursorUtil.getColumnIndexOrThrow(_cursor, "word");
                    int _cursorIndexOfTras2layer = CursorUtil.getColumnIndexOrThrow(_cursor, "tras2layer");
                    int _cursorIndexOfOrigin1layer = CursorUtil.getColumnIndexOrThrow(_cursor, "origin1layer");
                    int _cursorIndexOfAnchorTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "anchorTimeMs");
                    int _cursorIndexOfVideoId = CursorUtil.getColumnIndexOrThrow(_cursor, "videoId");
                    int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
                    int _cursorIndexOfSource = CursorUtil.getColumnIndexOrThrow(_cursor, "source");
                    int _cursorIndexOfNextReviewAt = CursorUtil.getColumnIndexOrThrow(_cursor, "nextReviewAt");
                    int _cursorIndexOfWrongCount = CursorUtil.getColumnIndexOrThrow(_cursor, "wrongCount");
                    int _cursorIndexOfReviewIntervalDays = CursorUtil.getColumnIndexOrThrow(_cursor, "reviewIntervalDays");
                    List _result = new ArrayList(_cursor.getCount());
                    while (_cursor.moveToNext()) {
                        int _tmpId = _cursor.getInt(_cursorIndexOfId);
                        String _tmpWord = _cursor.getString(_cursorIndexOfWord);
                        Intrinsics.checkNotNullExpressionValue(_tmpWord, "getString(...)");
                        if (_cursor.isNull(_cursorIndexOfTras2layer)) {
                            _tmpTras2layer = null;
                        } else {
                            _tmpTras2layer = _cursor.getString(_cursorIndexOfTras2layer);
                        }
                        if (_cursor.isNull(_cursorIndexOfOrigin1layer)) {
                            _tmpOrigin1layer = null;
                        } else {
                            _tmpOrigin1layer = _cursor.getString(_cursorIndexOfOrigin1layer);
                        }
                        long _tmpAnchorTimeMs = _cursor.getLong(_cursorIndexOfAnchorTimeMs);
                        if (_cursor.isNull(_cursorIndexOfVideoId)) {
                            _tmpVideoId = null;
                        } else {
                            String _tmpVideoId2 = _cursor.getString(_cursorIndexOfVideoId);
                            _tmpVideoId = _tmpVideoId2;
                        }
                        long _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
                        String _tmpSource = _cursor.getString(_cursorIndexOfSource);
                        Intrinsics.checkNotNullExpressionValue(_tmpSource, "getString(...)");
                        long _tmpNextReviewAt = _cursor.getLong(_cursorIndexOfNextReviewAt);
                        int _tmpWrongCount = _cursor.getInt(_cursorIndexOfWrongCount);
                        int _tmpReviewIntervalDays = _cursor.getInt(_cursorIndexOfReviewIntervalDays);
                        VocabularyEntity _item = new VocabularyEntity(_tmpId, _tmpWord, _tmpTras2layer, _tmpOrigin1layer, _tmpAnchorTimeMs, _tmpVideoId, _tmpTimestamp, _tmpSource, _tmpNextReviewAt, _tmpWrongCount, _tmpReviewIntervalDays);
                        _result.add(_item);
                    }
                    return _result;
                } finally {
                    _cursor.close();
                }
            }

            protected final void finalize() {
                _statement.release();
            }
        });
    }

    @Override // com.viitor.data.local.VocabularyDao
    public Flow<List<VocabularyEntity>> getWordsForReview() {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.INSTANCE.acquire("SELECT * FROM vocabulary_vault ORDER BY nextReviewAt ASC, wrongCount DESC", 0);
        return CoroutinesRoom.INSTANCE.createFlow(this.__db, false, new String[]{"vocabulary_vault"}, new Callable<List<? extends VocabularyEntity>>() { // from class: com.viitor.data.local.VocabularyDao_Impl$getWordsForReview$1
            @Override // java.util.concurrent.Callable
            public List<? extends VocabularyEntity> call() {
                RoomDatabase roomDatabase;
                String _tmpTras2layer;
                String _tmpOrigin1layer;
                String _tmpVideoId;
                roomDatabase = VocabularyDao_Impl.this.__db;
                Cursor _cursor = DBUtil.query(roomDatabase, _statement, false, null);
                try {
                    int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
                    int _cursorIndexOfWord = CursorUtil.getColumnIndexOrThrow(_cursor, "word");
                    int _cursorIndexOfTras2layer = CursorUtil.getColumnIndexOrThrow(_cursor, "tras2layer");
                    int _cursorIndexOfOrigin1layer = CursorUtil.getColumnIndexOrThrow(_cursor, "origin1layer");
                    int _cursorIndexOfAnchorTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "anchorTimeMs");
                    int _cursorIndexOfVideoId = CursorUtil.getColumnIndexOrThrow(_cursor, "videoId");
                    int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
                    int _cursorIndexOfSource = CursorUtil.getColumnIndexOrThrow(_cursor, "source");
                    int _cursorIndexOfNextReviewAt = CursorUtil.getColumnIndexOrThrow(_cursor, "nextReviewAt");
                    int _cursorIndexOfWrongCount = CursorUtil.getColumnIndexOrThrow(_cursor, "wrongCount");
                    int _cursorIndexOfReviewIntervalDays = CursorUtil.getColumnIndexOrThrow(_cursor, "reviewIntervalDays");
                    List _result = new ArrayList(_cursor.getCount());
                    while (_cursor.moveToNext()) {
                        int _tmpId = _cursor.getInt(_cursorIndexOfId);
                        String _tmpWord = _cursor.getString(_cursorIndexOfWord);
                        Intrinsics.checkNotNullExpressionValue(_tmpWord, "getString(...)");
                        if (_cursor.isNull(_cursorIndexOfTras2layer)) {
                            _tmpTras2layer = null;
                        } else {
                            _tmpTras2layer = _cursor.getString(_cursorIndexOfTras2layer);
                        }
                        if (_cursor.isNull(_cursorIndexOfOrigin1layer)) {
                            _tmpOrigin1layer = null;
                        } else {
                            _tmpOrigin1layer = _cursor.getString(_cursorIndexOfOrigin1layer);
                        }
                        long _tmpAnchorTimeMs = _cursor.getLong(_cursorIndexOfAnchorTimeMs);
                        if (_cursor.isNull(_cursorIndexOfVideoId)) {
                            _tmpVideoId = null;
                        } else {
                            String _tmpVideoId2 = _cursor.getString(_cursorIndexOfVideoId);
                            _tmpVideoId = _tmpVideoId2;
                        }
                        long _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
                        String _tmpSource = _cursor.getString(_cursorIndexOfSource);
                        Intrinsics.checkNotNullExpressionValue(_tmpSource, "getString(...)");
                        long _tmpNextReviewAt = _cursor.getLong(_cursorIndexOfNextReviewAt);
                        int _tmpWrongCount = _cursor.getInt(_cursorIndexOfWrongCount);
                        int _tmpReviewIntervalDays = _cursor.getInt(_cursorIndexOfReviewIntervalDays);
                        VocabularyEntity _item = new VocabularyEntity(_tmpId, _tmpWord, _tmpTras2layer, _tmpOrigin1layer, _tmpAnchorTimeMs, _tmpVideoId, _tmpTimestamp, _tmpSource, _tmpNextReviewAt, _tmpWrongCount, _tmpReviewIntervalDays);
                        _result.add(_item);
                    }
                    return _result;
                } finally {
                    _cursor.close();
                }
            }

            protected final void finalize() {
                _statement.release();
            }
        });
    }

    /* compiled from: VocabularyDao_Impl.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004H\u0007¨\u0006\u0006"}, d2 = {"Lcom/viitor/data/local/VocabularyDao_Impl$Companion;", "", "()V", "getRequiredConverters", "", "Ljava/lang/Class;", "android_debug"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final List<Class<?>> getRequiredConverters() {
            return CollectionsKt.emptyList();
        }
    }
}
