package fr.jeudes10000;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.InputFilter;
import android.text.InputType;
import android.view.Gravity;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.NumberPicker;
import android.widget.ScrollView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public final class MainActivity extends Activity {
    private static final int TARGET_SCORE = 10000;
    private static final int MAX_POINTS_INPUT_LENGTH = 7;
    private static final int INK = 0xFF18312C;
    private static final int MUTED = 0xFF64756F;
    private static final int GREEN = 0xFF167D68;
    private static final int BACKGROUND = 0xFFF5F7F6;
    private static final int WHITE = 0xFFFFFFFF;
    private static final int LINE = 0xFFE2E9E6;
    private static final int SUPPORT_BG = 0xFFFDF2F4;
    private static final int SUPPORT_LINE = 0xFFF3D1D8;
    private static final int SUPPORT_ACCENT = 0xFFB83254;
    private static final String GITHUB_SPONSORS_URL = "https://github.com/sponsors/furcy75";

    // Language indices: 0=FR, 1=EN, 2=ES, 3=IT, 4=DE, 5=PT, 6=NL, 7=RU, 8=ZH, 9=JA
    private static final String[] LANGUAGE_FLAGS = {
            "🇫🇷", "🇬🇧", "🇪🇸", "🇮🇹", "🇩🇪", "🇵🇹", "🇳🇱", "🇷🇺", "🇨🇳", "🇯🇵"
    };
    private static final String[] LANGUAGE_TAGS = {
            "fr", "en", "es", "it", "de", "pt", "nl", "ru", "zh", "ja"
    };
    private static final int LANGUAGE_COUNT = LANGUAGE_TAGS.length;

    private static final Map<String, String[]> TEXT = new HashMap<>();
    static {
        TEXT.put("home", new String[]{
                "Dice10K", "Dice10K", "Dice10K", "Dice10K", "Dice10K",
                "Dice10K", "Dice10K", "Dice10K", "Dice10K", "Dice10K"
        });
        TEXT.put("tagline", new String[]{
                "Jeu des 10 000 · Une partie, tous les scores, sans rien perdre.",
                "10,000 Dice Game · One game, every score, nothing lost.",
                "Juego de los 10 000 · Una partida, todos los puntos, sin perder nada.",
                "Gioco dei 10.000 · Una partita, tutti i punti, senza perdere nulla.",
                "Zehntausend · Ein Spiel, alle Punkte, nichts geht verloren.",
                "Jogo dos 10.000 · Uma partida, todos os pontos, sem perder nada.",
                "Tienduizend · Eén spel, alle punten, niets gaat verloren.",
                "Игра 10 000 · Одна партия, все очки, ничего не потеряно.",
                "一万点骰子游戏 · 一局游戏，记录每一分，永不丢失。",
                "10,000ダイスゲーム · すべてのスコアを確実に記録。"
        });
        TEXT.put("resume", new String[]{
                "Reprendre la partie", "Resume game", "Continuar partida", "Riprendi partita", "Spiel fortsetzen",
                "Retomar partida", "Spel hervatten", "Продолжить партию", "继续游戏", "ゲームを再開"
        });
        TEXT.put("no_active", new String[]{
                "Aucune partie en cours", "No game in progress", "No hay partidas en curso", "Nessuna partita in corso", "Kein laufendes Spiel",
                "Nenhuma partida em andamento", "Geen actief spel", "Нет активной партии", "没有进行中的游戏", "進行中のゲームはありません"
        });
        TEXT.put("new_game", new String[]{
                "Nouvelle partie", "New game", "Nueva partida", "Nuova partita", "Neues Spiel",
                "Nova partida", "Nieuw spel", "Новая партия", "新游戏", "新しいゲーム"
        });
        TEXT.put("recent", new String[]{
                "Dernières parties", "Recent games", "Partidas recientes", "Partite recenti", "Letzte Spiele",
                "Partidas recentes", "Recente spellen", "Недавние партии", "最近的游戏", "最近のゲーム"
        });
        TEXT.put("rules", new String[]{
                "Règles du jeu", "Game rules", "Reglas del juego", "Regole del gioco", "Spielregeln",
                "Regras do jogo", "Spelregels", "Правила игры", "游戏规则", "ゲームルール"
        });
        TEXT.put("language", new String[]{
                "Langue", "Language", "Idioma", "Lingua", "Sprache",
                "Idioma", "Taal", "Язык", "语言", "言語"
        });
        TEXT.put("players", new String[]{
                "Joueurs", "Players", "Jugadores", "Giocatori", "Spieler",
                "Jogadores", "Spelers", "Игроки", "玩家", "プレイヤー"
        });
        TEXT.put("choose_players", new String[]{
                "Choisissez le nombre de joueurs et leurs noms.",
                "Choose the number of players and their names.",
                "Elige el número de jugadores y sus nombres.",
                "Scegli il numero di giocatori e i loro nomi.",
                "Wähle die Anzahl der Spieler und ihre Namen.",
                "Escolha o número de jogadores e seus nomes.",
                "Kies het aantal spelers en hun namen.",
                "Выберите количество игроков и их имена.",
                "选择玩家人数并输入姓名。",
                "プレイヤー人数と名前を入力してください。"
        });
        TEXT.put("start", new String[]{
                "Commencer la partie", "Start game", "Empezar partida", "Inizia partita", "Spiel starten",
                "Iniciar partida", "Spel starten", "Начать партию", "开始游戏", "ゲームを開始"
        });
        TEXT.put("back", new String[]{
                "Retour", "Back", "Volver", "Indietro", "Zurück",
                "Voltar", "Terug", "Назад", "返回", "戻る"
        });
        TEXT.put("scoreboard", new String[]{
                "Scores", "Scoreboard", "Marcador", "Punteggi", "Punktestand",
                "Placar", "Scorebord", "Счёт", "记分板", "スコアボード"
        });
        TEXT.put("target", new String[]{
                "Victoire à exactement 10 000 points",
                "Win at exactly 10,000 points",
                "Victoria con exactamente 10 000 puntos",
                "Vittoria a esattamente 10.000 punti",
                "Sieg bei genau 10.000 Punkten",
                "Vitória com exatamente 10.000 pontos",
                "Winst bij precies 10.000 punten",
                "Победа при ровно 10 000 очках",
                "恰好达到 10,000 分获胜",
                "ちょうど10,000点で勝利"
        });
        TEXT.put("total", new String[]{
                "Total", "Total", "Total", "Totale", "Gesamt",
                "Total", "Totaal", "Итого", "总分", "合計"
        });
        TEXT.put("record", new String[]{
                "Inscrire un score", "Record a score", "Anotar puntos", "Registra punteggio", "Punkte eintragen",
                "Registrar pontuação", "Score invoeren", "Записать очки", "记录分数", "スコアを記録"
        });
        TEXT.put("current_turn", new String[]{
                "À vous de jouer : ", "Current player: ", "Turno de: ", "Turno di: ", "Am Zug: ",
                "Vez de: ", "Aan de beurt: ", "Ход игрока: ", "当前回合：", "現在の手番："
        });
        TEXT.put("paliers", new String[]{
                "Paliers récents", "Recent score tiers", "Últimos niveles", "Scaglioni recenti", "Letzte Stufen",
                "Patamares recentes", "Recente treden", "Последние ступени", "最近得分记录", "最近のスコア段階"
        });
        TEXT.put("details", new String[]{
                "Détail", "Details", "Detalle", "Dettagli", "Details",
                "Detalhes", "Details", "Детали", "详情", "詳細"
        });
        TEXT.put("detail_title", new String[]{
                "Paliers de ", "Score tiers for ", "Niveles de ", "Scaglioni di ", "Stufen von ",
                "Patamares de ", "Treden van ", "Ступени игрока ", "得分详情：", "スコア段階："
        });
        TEXT.put("tap_details", new String[]{
                "Touchez un joueur pour voir ses paliers.",
                "Tap a player to view their score tiers.",
                "Toca un jugador para ver sus niveles.",
                "Tocca un giocatore per vedere i suoi scaglioni.",
                "Tippe auf einen Spieler, um seine Stufen zu sehen.",
                "Toque em um jogador para ver seus patamares.",
                "Tik op een speler om de treden te bekijken.",
                "Нажмите на игрока, чтобы посмотреть его ступени.",
                "点击玩家查看其得分阶段。",
                "プレイヤーをタップして段階を表示。"
        });
        TEXT.put("no_paliers", new String[]{
                "Aucun palier. Il faut marquer 600 points en un tour pour entrer ou rouvrir le score.",
                "No score tier yet. Score 600 points in one turn to enter or reopen.",
                "Aún no hay nivel. Anota 600 puntos en un turno para entrar o volver a abrir.",
                "Nessuno scaglione. Segna 600 punti in un turno per entrare o riaprire il punteggio.",
                "Noch keine Stufe. Erziele 600 Punkte in einem Zug für den Einstieg oder Wiedereinstieg.",
                "Nenhum patamar ainda. Faça 600 pontos em um turno para entrar ou reabrir.",
                "Nog geen trede. Scoor 600 punten in één beurt om in te stappen of te heropenen.",
                "Пока нет ступеней. Наберите 600 очков за один ход, чтобы войти или открыть счёт заново.",
                "暂无得分阶段。单回合至少获得 600 分才能开局或重新开局。",
                "まだ段階がありません。1ターンで600点以上獲得すると開始・再開できます。"
        });
        TEXT.put("palier", new String[]{
                "Palier", "Tier", "Nivel", "Scaglione", "Stufe",
                "Patamar", "Trede", "Ступень", "阶段", "段階"
        });
        TEXT.put("removed", new String[]{
                "retiré", "removed", "retirado", "rimosso", "entfernt",
                "removido", "verwijderd", "снято", "已扣除", "取消済"
        });
        TEXT.put("need_600", new String[]{
                "Il faut au moins 600 points en un seul tour pour entrer ou rouvrir le score. Score ignoré.",
                "At least 600 points in one turn are required to enter or reopen. Score ignored.",
                "Se necesitan al menos 600 puntos en un turno para entrar o volver a abrir. Puntuación ignorada.",
                "Servono almeno 600 punti in un solo turno per entrare o riaprire. Punteggio ignorato.",
                "Mindestens 600 Punkte in einem Zug sind für den Einstieg nötig. Punkte ignoriert.",
                "São necessários pelo menos 600 pontos em um turno para entrar ou reabrir. Pontuação ignorada.",
                "Minimaal 600 punten in één beurt nodig om in te stappen of te heropenen. Score genegeerd.",
                "Для входа или повторного открытия нужно минимум 600 очков за ход. Очки не засчитаны.",
                "单回合至少需要 600 分才能开局或重新开局。本次得分已忽略。",
                "開始・再開には1ターンで600点以上が必要です。スコアは無視されました。"
        });
        TEXT.put("exact_goal_failure", new String[]{
                "Il fallait atteindre exactement 10 000 points. Score refusé, tour compté comme un échec.",
                "You must reach exactly 10,000 points. The score was rejected and the turn counts as a failure.",
                "Hay que llegar exactamente a 10 000 puntos. Puntuación rechazada; el turno cuenta como fallo.",
                "Devi raggiungere esattamente 10.000 punti. Punteggio rifiutato, il turno conta come fallo.",
                "Du musst genau 10.000 Punkte erreichen. Punkte abgelehnt, Zug zählt als Fehlwurf.",
                "É preciso atingir exatamente 10.000 pontos. Pontuação recusada; o turno conta como falha.",
                "Je moet precies 10.000 punten halen. Score geweigerd; de beurt telt als misser.",
                "Нужно набрать ровно 10 000 очков. Очки отклонены, ход засчитан как промах.",
                "必须恰好达到 10,000 分。超出分数被拒，本回合记为失败。",
                "ちょうど10,000点にする必要があります。超過したため失敗扱いとなります。"
        });
        TEXT.put("select_player", new String[]{
                "Choisir un joueur", "Choose a player", "Elegir jugador", "Scegli un giocatore", "Spieler wählen",
                "Escolher jogador", "Kies een speler", "Выберите игрока", "选择玩家", "プレイヤーを選択"
        });
        TEXT.put("points_hint", new String[]{
                "Points (négatif pour une correction)",
                "Points (negative to correct)",
                "Puntos (negativos para corregir)",
                "Punti (negativo per correggere)",
                "Punkte (negativ zur Korrektur)",
                "Pontos (negativo para corrigir)",
                "Punten (negatief om te corrigeren)",
                "Очки (отрицательное для коррекции)",
                "分数（输入负数进行修正）",
                "点数（修正時はマイナス入力）"
        });
        TEXT.put("save_score", new String[]{
                "Valider", "Save", "Guardar", "Salva", "Speichern",
                "Salvar", "Opslaan", "Сохранить", "保存", "記録"
        });
        TEXT.put("failure", new String[]{
                "Échec : tour perdu", "Farkle: turn lost", "Fallo: turno perdido", "Fallo: turno perso", "Fehlwurf: Zug verloren",
                "Falha: turno perdido", "Misser: beurt verloren", "Промах: ход потерян", "失败：本回合无得分", "失敗：ターン終了"
        });
        TEXT.put("evolution", new String[]{
                "Évolution des scores", "Score history", "Evolución de puntos", "Storico punteggi", "Punkteverlauf",
                "Histórico de pontos", "Scoreverloop", "История очков", "分数历史", "スコア履歴"
        });
        TEXT.put("nothing_yet", new String[]{
                "Aucune saisie pour le moment.",
                "No scores recorded yet.",
                "Todavía no hay puntuaciones.",
                "Nessun punteggio registrato.",
                "Noch keine Einträge vorhanden.",
                "Nenhuma pontuação registrada ainda.",
                "Nog geen scores ingevoerd.",
                "Записей пока нет.",
                "暂无得分记录。",
                "まだスコアの記録がありません。"
        });
        TEXT.put("undo", new String[]{
                "Annuler", "Undo", "Deshacer", "Annulla", "Rückgängig",
                "Desfazer", "Ongedaan maken", "Отменить", "撤销", "取り消す"
        });
        TEXT.put("confirm_undo", new String[]{
                "Supprimer cette saisie ? Le total sera recalculé.",
                "Delete this entry? The total will be recalculated.",
                "¿Eliminar esta anotación? Se recalculará el total.",
                "Eliminare questa voce? Il totale verrà ricalcolato.",
                "Diesen Eintrag löschen? Der Punktestand wird neu berechnet.",
                "Excluir este lançamento? O total será recalculado.",
                "Deze invoer verwijderen? Het totaal wordt opnieuw berekend.",
                "Удалить эту запись? Сумма будет пересчитана.",
                "确定删除此条记录？总分将重新计算。",
                "この記録を削除しますか？合計が再計算されます。"
        });
        TEXT.put("cancel", new String[]{
                "Garder", "Keep", "Conservar", "Mantieni", "Behalten",
                "Manter", "Behouden", "Оставить", "保留", "残す"
        });
        TEXT.put("confirm", new String[]{
                "Supprimer", "Delete", "Eliminar", "Elimina", "Löschen",
                "Excluir", "Verwijderen", "Удалить", "删除", "削除"
        });
        TEXT.put("no_players", new String[]{
                "Ajoutez au moins 2 joueurs.",
                "Add at least 2 players.",
                "Añade al menos 2 jugadores.",
                "Aggiungi almeno 2 giocatori.",
                "Füge mindestens 2 Spieler hinzu.",
                "Adicione pelo menos 2 jogadores.",
                "Voeg minstens 2 spelers toe.",
                "Добавьте минимум 2 игроков.",
                "请至少添加 2 名玩家。",
                "2人以上のプレイヤーを追加してください。"
        });
        TEXT.put("enter_points", new String[]{
                "Saisissez un nombre de points différent de zéro.",
                "Enter a non-zero number of points.",
                "Introduce una cantidad de puntos distinta de cero.",
                "Inserisci un numero di punti diverso da zero.",
                "Gib eine Punktzahl ungleich null ein.",
                "Informe uma pontuação diferente de zero.",
                "Voer een aantal punten ongelijk aan nul in.",
                "Введите ненулевое количество очков.",
                "请输入非零分数。",
                "0以外の点数を入力してください。"
        });
        TEXT.put("wins", new String[]{
                "Victoire de", "Winner:", "Ganador:", "Vincitore:", "Sieger:",
                "Vencedor:", "Winnaar:", "Победитель:", "获胜者：", "勝者："
        });
        TEXT.put("finished", new String[]{
                "Partie terminée", "Game finished", "Partida terminada", "Partita terminata", "Spiel beendet",
                "Partida encerrada", "Spel afgelopen", "Партия завершена", "游戏结束", "ゲーム終了"
        });
        TEXT.put("history_winner", new String[]{
                "Partie terminée · Vainqueur : ",
                "Finished · Winner: ",
                "Partida terminada · Ganador: ",
                "Terminata · Vincitore: ",
                "Beendet · Sieger: ",
                "Encerrada · Vencedor: ",
                "Afgelopen · Winnaar: ",
                "Завершена · Победитель: ",
                "已结束 · 获胜者：",
                "終了 · 勝者："
        });
        TEXT.put("ongoing", new String[]{
                "En cours", "In progress", "En curso", "In corso", "Läuft",
                "Em andamento", "Bezig", "В процессе", "进行中", "進行中"
        });
        TEXT.put("no_history", new String[]{
                "Aucune partie enregistrée.",
                "No games recorded.",
                "No hay partidas guardadas.",
                "Nessuna partita salvata.",
                "Keine gespeicherten Spiele.",
                "Nenhuma partida salva.",
                "Geen opgeslagen spellen.",
                "Нет сохранённых партий.",
                "暂无历史游戏记录。",
                "保存されたゲームはありません。"
        });
        TEXT.put("game", new String[]{
                "Partie", "Game", "Partida", "Partita", "Spiel",
                "Partida", "Spel", "Партия", "游戏", "ゲーム"
        });
        TEXT.put("delete_game", new String[]{
                "Supprimer la partie", "Delete game", "Eliminar partida", "Elimina partita", "Spiel löschen",
                "Excluir partida", "Spel verwijderen", "Удалить партию", "删除游戏", "ゲームを削除"
        });
        TEXT.put("abandon_game", new String[]{
                "Abandonner sans sauvegarder",
                "Discard without saving",
                "Abandonar sin guardar",
                "Abbandona senza salvare",
                "Ohne Speichern verwerfen",
                "Descartar sem salvar",
                "Stoppen zonder opslaan",
                "Завершить без сохранения",
                "放弃且不保存",
                "保存せずに破棄"
        });
        TEXT.put("confirm_delete_game", new String[]{
                "Cette partie et tous ses scores seront définitivement supprimés. Continuer ?",
                "This game and all its scores will be permanently deleted. Continue?",
                "Esta partida y todas sus puntuaciones se eliminarán definitivamente. ¿Continuar?",
                "Questa partita e tutti i suoi punteggi saranno eliminati definitivamente. Continuare?",
                "Dieses Spiel und alle zugehörigen Punkte werden dauerhaft gelöscht. Fortfahren?",
                "Esta partida e todas as suas pontuações serão excluídas permanentemente. Continuar?",
                "Dit spel en alle scores worden definitief verwijderd. Doorgaan?",
                "Эта партия и все её очки будут удалены навсегда. Продолжить?",
                "此游戏及其所有分数将被永久删除。是否继续？",
                "このゲームとすべてのスコアが完全に削除されます。続行しますか？"
        });
        TEXT.put("cancel_action", new String[]{
                "Annuler", "Cancel", "Cancelar", "Annulla", "Abbrechen",
                "Cancelar", "Annuleren", "Отмена", "取消", "キャンセル"
        });
        TEXT.put("game_not_found", new String[]{
                "Cette partie n’existe plus.",
                "This game no longer exists.",
                "Esta partida ya no existe.",
                "Questa partita non esiste più.",
                "Dieses Spiel existiert nicht mehr.",
                "Esta partida não existe mais.",
                "Dit spel bestaat niet meer.",
                "Эта партия больше не существует.",
                "该游戏已不存在。",
                "このゲームは既に存在しません。"
        });
        TEXT.put("failure_event", new String[]{
                "Échec", "Farkle", "Fallo", "Fallo", "Fehlwurf",
                "Falha", "Misser", "Промах", "失败", "失敗"
        });
        TEXT.put("correction", new String[]{
                "Correction", "Correction", "Corrección", "Correzione", "Korrektur",
                "Correção", "Correctie", "Коррекция", "修正", "修正"
        });
        TEXT.put("points", new String[]{
                "points", "points", "puntos", "punti", "Punkte",
                "pontos", "punten", "очков", "分", "点"
        });
        TEXT.put("theft", new String[]{
                "Vol de points", "Points stolen", "Robo de puntos", "Furto di punti", "Punktediebstahl",
                "Roubo de pontos", "Punten gestolen", "Сброс очков", "分数抵消", "スコア奪取"
        });
        TEXT.put("theft_popup_title", new String[]{
                "Vol de points", "Points stolen", "Robo de puntos", "Furto di punti", "Punktediebstahl",
                "Roubo de pontos", "Punten gestolen", "Сброс очков", "分数抵消", "スコア奪取"
        });
        TEXT.put("theft_popup_intro", new String[]{
                "Égalité : les points suivants sont retirés :",
                "Tie: the following points are removed:",
                "Empate: se quitan los siguientes puntos:",
                "Pareggio: vengono rimossi i seguenti punti:",
                "Gleichstand: Folgende Punkte werden abgezogen:",
                "Empate: os seguintes pontos foram removidos:",
                "Gelijkspel: de volgende punten worden verwijderd:",
                "Равенство очков: сняты следующие очки:",
                "分数持平：以下分数已被扣除：",
                "同点発生：以下の点数が取り消されました："
        });
        TEXT.put("theft_popup_item", new String[]{
                "%1$s rejoint le total de %2$s : %2$s perd %3$s points.",
                "%1$s reaches %2$s's total: %2$s loses %3$s points.",
                "%1$s alcanza el total de %2$s: %2$s pierde %3$s puntos.",
                "%1$s raggiunge il totale di %2$s: %2$s perde %3$s punti.",
                "%1$s erreicht den Stand von %2$s: %2$s verliert %3$s Punkte.",
                "%1$s iguala o total de %2$s: %2$s perde %3$s pontos.",
                "%1$s bereikt het totaal van %2$s: %2$s verliest %3$s punten.",
                "%1$s сравнивается с %2$s: %2$s теряет %3$s очков.",
                "%1$s 追平了 %2$s 的总分：%2$s 失去 %3$s 分。",
                "%1$s が %2$s と同点になりました：%2$s は %3$s 点を失います。"
        });
        TEXT.put("opening_ignored", new String[]{
                "Ouverture non atteinte (score ignoré)",
                "Opening threshold missed (score ignored)",
                "No alcanzó el mínimo de apertura (puntuación ignorada)",
                "Soglia di apertura non raggiunta (punteggio ignorato)",
                "Einstiegshürde nicht erreicht (Punkte ignoriert)",
                "Mínimo de abertura não atingido (ignorado)",
                "Instapdrempel niet gehaald (score genegeerd)",
                "Порог входа не достигнут (очки не засчитаны)",
                "未达到开局门槛（得分已忽略）",
                "開始条件未満（スコア無視）"
        });
        TEXT.put("legacy_theft", new String[]{
                "Ancien score annulé",
                "Previous score voided",
                "Puntuación anterior anulada",
                "Punteggio precedente annullato",
                "Vorherige Punkte gestrichen",
                "Pontuação anterior anulada",
                "Vorige score vervallen",
                "Предыдущие очки аннулированы",
                "先前得分已作废",
                "以前のスコア無効"
        });
        TEXT.put("three_failures", new String[]{
                "Perte après 3 échecs",
                "Loss after 3 failures",
                "Pérdida tras 3 fallos",
                "Perdita dopo 3 falli",
                "Verlust nach 3 Fehlwürfen",
                "Perda após 3 falhas",
                "Verlies na 3 missers",
                "Потеря после 3 промахов",
                "连续 3 次失败扣分",
                "3回失敗による減点"
        });
        TEXT.put("rules_intro", new String[]{
                "Une variante courante : convenez des règles avant de commencer, car elles varient selon les tables.",
                "A common variant: agree on the rules before playing, as they vary between tables.",
                "Una variante habitual: acordad las reglas antes de jugar, ya que varían según la mesa.",
                "Una variante comune: concordate le regole prima di iniziare, poiché variano da tavolo a tavolo.",
                "Eine gängige Variante: Einigt euch vor Spielbeginn auf die Regeln, da sie je nach Runde variieren.",
                "Uma variante comum: combinem as regras antes de jogar, pois elas variam entre mesas.",
                "Een veelvoorkomende variant: spreek de regels vooraf af, want ze verschillen per groep.",
                "Распространённый вариант: договоритесь о правилах заранее, так как они могут различаться.",
                "常见规则变体：不同牌桌的规则可能略有差异，请在开局前协商一致。",
                "一般的なルール例です。ローカルルールがあるため、開始前にルールを確認してください。"
        });
        TEXT.put("rules_body", new String[]{
                "OBJECTIF ET OUVERTURE\nAtteindre exactement 10 000 points pour gagner. Dépasser 10 000 annule les points du tour et compte comme un échec. Pour entrer dans la partie, il faut marquer au moins 600 points en un tour. En dessous, le score est ignoré. Si le total retombe à 0 ou moins, il faut refaire 600 points en un tour pour rouvrir le score.\n\nPOINTS ET COMBINAISONS\nChaque 1 vaut 100 points et chaque 5 vaut 50 points. Un brelan vaut 1 000 points avec trois 1, sinon la valeur du dé multipliée par 100. Quatre, cinq ou six dés identiques valent respectivement 2, 3 ou 4 fois le brelan. Une suite de 1 à 6 ou trois paires valent 1 500 points.\n\nÉCHEC ET PALIERS\nSans combinaison, le tour s'arrête et rapporte 0 point. Les échecs sont rattachés au palier courant. Au troisième échec de ce palier, son gain est retiré ; les croix du palier précédent sont conservées.\n\nÉGALITÉ ET VOL DE POINTS\nSi un joueur rejoint exactement le total d'un adversaire, celui-ci perd les points de son dernier tour réussi. Exemple : il passe de 800 à 600 si son dernier gain était de 200. On vérifie ensuite les nouvelles égalités et les pertes continuent en cascade. Un même gain ne peut être retiré qu'une fois.\n\nTOUR SUIVANT\nAprès un score validé ou un échec, le tour passe au joueur suivant. Une correction manuelle ne change pas le joueur courant. Les combinaisons et les conditions de fin peuvent varier selon les joueurs ; l'application suit les scores, elle ne lance pas les dés.",
                "GOAL AND OPENING\nReach exactly 10,000 points to win. Going over 10,000 cancels the turn's points and counts as a failure. To enter the game, score at least 600 points in one turn. A lower score is ignored. If the total falls to 0 or below, score 600 in one turn again to reopen.\n\nPOINTS AND COMBINATIONS\nEach 1 is worth 100 points and each 5 is worth 50. Three 1s are worth 1,000 points; any other three of a kind is worth the die value multiplied by 100. Four, five, or six matching dice are worth 2, 3, or 4 times the three-of-a-kind score. A straight from 1 to 6 or three pairs is worth 1,500 points.\n\nFAILURES AND TIERS\nScoring no combination ends the turn and scores 0. Failures belong to the current tier. On its third failure, that tier's gain is removed; the previous tier's crosses are kept.\n\nTIES AND STOLEN POINTS\nIf a player reaches exactly an opponent's total, that opponent loses the points from their latest successful turn. Example: they drop from 800 to 600 if their latest gain was 200. New ties are then checked and losses repeat in a cascade. A gain can only be removed once.\n\nNEXT TURN\nAfter a score or failure, play passes to the next player. A manual correction does not change the current player. Combinations and end-game rules may vary; this app tracks scores but does not roll dice.",
                "OBJETIVO Y APERTURA\nLlega exactamente a 10 000 puntos para ganar. Superar los 10 000 anula los puntos del turno y cuenta como fallo. Para entrar en la partida, hay que anotar al menos 600 puntos en un turno. Una puntuación menor se ignora. Si el total vuelve a 0 o menos, hay que anotar 600 puntos en un turno para reabrir el marcador.\n\nPUNTOS Y COMBINACIONES\nCada 1 vale 100 puntos y cada 5 vale 50. Tres 1 valen 1 000 puntos; cualquier otro trío vale el valor del dado multiplicado por 100. Cuatro, cinco o seis dados iguales valen 2, 3 o 4 veces el valor del trío. Una escalera del 1 al 6 o tres parejas valen 1 500 puntos.\n\nFALLOS Y NIVELES\nNo conseguir una combinación termina el turno y suma 0. Los fallos pertenecen al nivel actual. Al tercer fallo, se quitan los puntos de ese nivel y se conservan las cruces del nivel anterior.\n\nEMPATES Y ROBO DE PUNTOS\nSi un jugador alcanza exactamente el total de un rival, este pierde los puntos de su último turno exitoso. Ejemplo: baja de 800 a 600 si su última ganancia fue de 200. Después se comprueban los nuevos empates y las pérdidas continúan en cascada. Cada ganancia solo se puede quitar una vez.\n\nTURNO SIGUIENTE\nDespués de anotar puntos o fallar, el turno pasa al siguiente jugador. Una corrección manual no cambia el jugador actual. Las combinaciones y las condiciones de final pueden variar; esta aplicación registra puntos, no lanza dados.",
                "OBIETTIVO E APERTURA\nRaggiungi esattamente 10.000 punti per vincere. Superare 10.000 annulla i punti del turno e conta come fallo. Per entrare in partita servono almeno 600 punti in un turno; un punteggio inferiore viene ignorato. Se il totale scende a 0 o meno, servono di nuovo 600 punti in un turno per riaprire.\n\nPUNTI E COMBINAZIONI\nOgni 1 vale 100 punti e ogni 5 vale 50. Tre 1 valgono 1.000 punti; qualsiasi altro tris vale il valore del dado moltiplicato per 100. Quattro, cinque o sei dadi uguali valgono 2, 3 o 4 volte il tris. Una scala da 1 a 6 o tre coppie valgono 1.500 punti.\n\nFALLI E SCAGLIONI\nSenza alcuna combinazione, il turno termina con 0 punti. I falli appartengono allo scaglione corrente. Al terzo fallo di uno scaglione, i suoi punti vengono rimossi; le croci dello scaglione precedente restano.\n\nPAREGGIO E FURTO DI PUNTI\nSe un giocatore raggiunge esattamente il totale di un avversario, questo perde i punti del suo ultimo turno riuscito. Esempio: scende da 800 a 600 se l'ultimo guadagno era 200. Si controllano poi nuovi pareggi e le perdite continuano a cascata. Uno stesso guadagno può essere rimosso una sola volta.\n\nTURNO SUCCESSIVO\nDopo un punteggio o un fallo, il turno passa al giocatore successivo. Una correzione manuale non cambia il giocatore corrente. Le combinazioni e le regole finali possono variare; l'app tiene traccia dei punti, non lancia i dadi.",
                "ZIEL UND EINSTIEG\nErreiche genau 10.000 Punkte, um zu gewinnen. Über 10.000 annulliert die Punkte des Zugs und zählt als Fehlwurf. Für den Einstieg sind mindestens 600 Punkte in einem Zug nötig; weniger wird ignoriert. Fällt der Stand auf 0 oder darunter, sind erneut 600 Punkte in einem Zug nötig.\n\nPUNKTE UND KOMBINATIONEN\nJede 1 zählt 100 Punkte und jede 5 zählt 50. Drei 1er zählen 1.000 Punkte; jeder andere Drilling zählt den Würfelwert mal 100. Vier, fünf oder sechs gleiche Würfel zählen das 2-, 3- bzw. 4-Fache des Drillings. Eine Straße von 1 bis 6 oder drei Paare zählen 1.500 Punkte.\n\nFEHLWÜRFE UND STUFEN\nOhne Kombination endet der Zug mit 0 Punkten. Fehlwürfe gehören zur aktuellen Stufe. Beim dritten Fehlwurf werden die Punkte dieser Stufe entfernt; die Kreuze der vorherigen Stufe bleiben erhalten.\n\nGLEICHSTAND UND PUNKTEDIEBSTAHL\nErreicht ein Spieler exakt den Stand eines Gegners, verliert dieser die Punkte seines letzten erfolgreichen Zugs. Beispiel: Er fällt von 800 auf 600, wenn der letzte Gewinn 200 war. Danach werden neue Gleichstände geprüft und Abzüge setzen sich als Kaskade fort. Jeder Gewinn kann nur einmal entfernt werden.\n\nNÄCHSTER ZUG\nNach Punkten oder Fehlwurf folgt der nächste Spieler. Eine manuelle Korrektur wechselt den Spieler nicht. Kombinationen und Endregeln können variieren; diese App zählt Punkte und würfelt nicht selbst.",
                "OBJETIVO E ABERTURA\nAtinja exatamente 10.000 pontos para vencer. Ultrapassar 10.000 anula os pontos do turno e conta como falha. Para entrar na partida, marque pelo menos 600 pontos em um turno; valores menores são ignorados. Se o total cair para 0 ou menos, é preciso fazer 600 pontos em um turno novamente para reabrir.\n\nPONTOS E COMBINAÇÕES\nCada 1 vale 100 pontos e cada 5 vale 50. Três 1s valem 1.000 pontos; qualquer outra trinca vale o valor do dado multiplicado por 100. Quatro, cinco ou seis dados iguais valem 2, 3 ou 4 vezes o valor da trinca. Uma sequência de 1 a 6 ou três pares valem 1.500 pontos.\n\nFALHAS E PATAMARES\nSem combinação, o turno termina com 0 ponto. As falhas pertencem ao patamar atual. Na terceira falha desse patamar, seus pontos são removidos; as marcas do patamar anterior são mantidas.\n\nEMPATES E ROUBO DE PONTOS\nSe um jogador atingir exatamente o total de um adversário, esse adversário perde os pontos de seu último turno bem-sucedido. Exemplo: cai de 800 para 600 se o último ganho foi 200. Novos empates são verificados em cascata. Cada ganho só pode ser removido uma vez.\n\nPRÓXIMO TURNO\nApós registrar pontos ou falha, a vez passa ao próximo jogador. Uma correção manual não muda o jogador atual. As combinações podem variar; o app apenas acompanha os pontos e não lança dados.",
                "DOEL EN INSTAP\nBehaal precies 10.000 punten om te winnen. Over 10.000 gaan annuleert de punten van de beurt en telt als misser. Om in het spel te komen heb je minstens 600 punten in één beurt nodig; minder wordt genegeerd. Zakt je totaal naar 0 of lager, dan heb je opnieuw 600 punten in één beurt nodig om te heropenen.\n\nPUNTEN EN COMBINATIES\nElke 1 is 100 punten waard en elke 5 is 50 punten. Drie enen zijn 1.000 punten; elke andere drie gelijke is de dobbelsteenwaarde maal 100. Vier, vijf of zes gelijke dobbelstenen leveren 2, 3 of 4 keer zoveel op. Een straat van 1 tot 6 of drie paren is 1.500 punten waard.\n\nMISSERS EN TREDEN\nZonder combinatie eindigt de beurt met 0 punten. Missers horen bij de huidige trede. Bij de derde misser van die trede worden de punten verwijderd; de kruisjes van de vorige trede blijven behouden.\n\nGELIJKSPEL EN PUNTEN STELEN\nKomt een speler op exact het totaal van een tegenstander, dan verliest die tegenstander de punten van zijn laatste geslaagde beurt. Voorbeeld: van 800 terug naar 600 als de laatste winst 200 was. Nieuwe gelijke standen werken door in een kettingreactie. Een winst kan maar één keer worden verwijderd.\n\nVOLGENDE BEURT\nNa een score of misser gaat de beurt naar de volgende speler. Een handmatige correctie verandert de huidige speler niet. Combinaties en eindregels kunnen verschillen; deze app houdt alleen de scores bij.",
                "ЦЕЛЬ И ВХОД В ИГРУ\nНаберите ровно 10 000 очков для победы. Превышение 10 000 аннулирует очки хода и засчитывается как промах. Для входа в игру нужно набрать минимум 600 очков за один ход; меньший результат игнорируется. Если счёт падает до 0 или ниже, нужно снова набрать 600 очков за ход.\n\nОЧКИ И КОМБИНАЦИИ\nКаждая 1 даёт 100 очков, каждая 5 — 50 очков. Три единицы — 1 000 очков; три другие одинаковые кости — номинал × 100. Четыре, пять или шесть одинаковых костей умножают тройку на 2, 3 или 4. Стрит от 1 до 6 или три пары дают 1 500 очков.\n\nПРОМАХИ И СТУПЕНИ\nБез комбинации ход заканчивается с 0 очками. Промахи привязаны к текущей ступени. При третьем промахе на ступени её очки снимаются; отметки предыдущей ступени сохраняются.\n\nРАВЕНСТВО И СБРОС ОЧКОВ\nЕсли игрок набирает ровно столько же очков, сколько у соперника, соперник теряет очки последнего удачного хода. Пример: с 800 до 600, если последний прирост был 200. Затем проверяются новые совпадения по цепочке. Один и тот же выигрыш можно снять только один раз.\n\nСЛЕДУЮЩИЙ ХОД\nПосле записи очков или промаха ход переходит к следующему игроку. Ручная коррекция не меняет текущего игрока. Комбинации могут различаться; приложение лишь ведёт счёт и не бросает кости.",
                "目标与开局\n恰好达到 10,000 分即可获胜。超过 10,000 分会取消本回合得分并记为一次失败。单回合至少获得 600 分才能开局，低于 600 分将被忽略。若总分降至 0 分或以下，需再次单回合获得 600 分才能重新开局。\n\n得分与组合\n每个 1 计 100 分，每个 5 计 50 分。三个 1 计 1,000 分；其他三个相同点数为点数 × 100。四个、五个、六个相同点数分别为三条分数的 2 倍、3 倍、4 倍。1 至 6 顺子或三对计 1,500 分。\n\n失败与阶段\n未掷出有效组合则本回合结束并得 0 分。失败标记归属于当前阶段。同一阶段累计三次失败时，该阶段得分将被扣除，前一阶段的失败标记保留。\n\n持平与连锁抵消\n若玩家总分恰好追平对手，对手将失去最近一次成功得分。例如：对手 800 分且上次得 200 分，则退回 600 分。随后会继续检测新持平并触发连锁抵消。每笔得分最多仅被扣除一次。\n\n下一回合\n记录得分或失败后，回合轮转至下一位玩家。手动修正不会切换当前玩家。具体规则因桌而异；本应用仅用于记分，不提供掷骰功能。",
                "目標と開始条件\nちょうど10,000点に到達すると勝利です。10,000点を超えると、そのターンの点数は無効となり失敗扱いになります。ゲームを開始するには1ターンで600点以上必要で、未満は無視されます。合計が0点以下になった場合は、再び1ターンで600点以上取る必要があります。\n\n点数と役\n1は100点、5は50点です。1が3個で1,000点、その他の3カードは出目×100点です。4個・5個・6個揃うと3カードの2倍・3倍・4倍になります。1〜6のストレートまたは3ペアは1,500点です。\n\n失敗と段階\n役が出ない場合、ターン終了となり0点です。失敗マークは現在の段階に記録されます。同じ段階で3回失敗すると、その段階の点数が取り消され、前の段階のマークが残ります。\n\n同点と連鎖奪取\n他のプレイヤーとちょうど同じ合計点になると、相手の直近の獲得点が取り消されます（例：800点で直近が200点なら600点に戻る）。さらに新たな同点が生じれば連鎖的に適用されます。同じ獲得点が取り消されるのは1回のみです。\n\n次のターン\nスコア記録または失敗の後、次のプレイヤーに手番が移ります。手動修正では手番は変わりません。役や終了条件はローカルルールにより異なります。本アプリはスコア記録専用です。"
        });
        TEXT.put("language_names", new String[]{
                "Français", "English", "Español", "Italiano", "Deutsch",
                "Português", "Nederlands", "Русский", "中文", "日本語"
        });
        TEXT.put("player_default", new String[]{
                "Joueur ", "Player ", "Jugador ", "Giocatore ", "Spieler ",
                "Jogador ", "Speler ", "Игрок ", "玩家 ", "プレイヤー "
        });
        TEXT.put("entry_saved", new String[]{
                "Score enregistré.", "Score saved.", "Puntuación guardada.", "Punteggio salvato.", "Punkte gespeichert.",
                "Pontuação salva.", "Score opgeslagen.", "Очки сохранены.", "分数已保存。", "スコアを記録しました。"
        });
        TEXT.put("tie_message", new String[]{
                "Égalité : chaque adversaire à ce total perd les points de son dernier tour réussi.",
                "Tie: each opponent at that total loses the points from their latest successful turn.",
                "Empate: cada rival con ese total pierde los puntos de su último turno exitoso.",
                "Pareggio: ogni avversario a questo totale perde i punti del suo ultimo turno riuscito.",
                "Gleichstand: Jeder Gegner mit diesem Stand verliert die Punkte seines letzten erfolgreichen Zugs.",
                "Empate: cada adversário com esse total perde os pontos do último turno bem-sucedido.",
                "Gelijkspel: elke tegenstander met dit totaal verliest de punten van zijn laatste geslaagde beurt.",
                "Равенство: каждый соперник с тем же счётом теряет очки последнего удачного хода.",
                "分数持平：所有同分对手失去各自最近一次成功得分。",
                "同点：同じ合計点の相手は直近の獲得点を失います。"
        });
        TEXT.put("three_failures_message", new String[]{
                "Trois échecs sur ce palier : son gain est retiré.",
                "Three failures on this tier: its gain is removed.",
                "Tres fallos en este nivel: se quitan sus puntos.",
                "Tre falli su questo scaglione: i suoi punti vengono rimossi.",
                "Drei Fehlwürfe auf dieser Stufe: Ihre Punkte werden abgezogen.",
                "Três falhas neste patamar: seus pontos foram removidos.",
                "Drie missers op deze trede: de punten worden verwijderd.",
                "Три промаха на этой ступени: очки ступени сняты.",
                "此阶段累计三次失败：该阶段得分已扣除。",
                "この段階で3回失敗：獲得点が取り消されました。"
        });
        TEXT.put("cascade_message", new String[]{
                "Les pertes ont été appliquées en cascade.",
                "The score losses were applied in a cascade.",
                "Las pérdidas se aplicaron en cascada.",
                "Le perdite sono state applicate a cascata.",
                "Die Punktabzüge wurden als Kaskade angewendet.",
                "As perdas foram aplicadas em cascata.",
                "De verliezen zijn in een kettingreactie toegepast.",
                "Снятие очков применено по цепочке.",
                "已按连锁规则扣除分数。",
                "減点が連鎖的に適用されました。"
        });
        TEXT.put("no_score_to_remove", new String[]{
                "Trois échecs consécutifs, mais aucun gain précédent à retirer.",
                "Three consecutive failures, but there is no previous score to remove.",
                "Tres fallos consecutivos, pero no hay puntos anteriores que quitar.",
                "Tre falli consecutivi, ma nessun punteggio precedente da rimuovere.",
                "Drei Fehlwürfe in Folge, aber keine vorherigen Punkte zum Abziehen.",
                "Três falhas seguidas, mas não há pontuação anterior para remover.",
                "Drie missers op rij, maar geen eerdere score om te verwijderen.",
                "Три промаха подряд, но нет предыдущих очков для снятия.",
                "连续三次失败，但没有可扣除的先前得分。",
                "3回連続失敗しましたが、取り消す獲得点がありません。"
        });
        TEXT.put("done", new String[]{
                "Terminer", "Finish", "Terminar", "Fine", "Fertig",
                "Concluir", "Voltooien", "Готово", "完成", "完了"
        });
        TEXT.put("support", new String[]{
                "♥  Soutenir le projet",
                "♥  Support the project",
                "♥  Apoyar el proyecto",
                "♥  Sostieni il progetto",
                "♥  Projekt unterstützen",
                "♥  Apoiar o projeto",
                "♥  Steun het project",
                "♥  Поддержать проект",
                "♥  支持本项目",
                "♥  プロジェクトを支援"
        });
        TEXT.put("support_title", new String[]{
                "Soutenir Dice10K",
                "Support Dice10K",
                "Apoyar a Dice10K",
                "Sostieni Dice10K",
                "Dice10K unterstützen",
                "Apoiar o Dice10K",
                "Steun Dice10K",
                "Поддержать Dice10K",
                "支持 Dice10K",
                "Dice10K を支援する"
        });
        TEXT.put("support_message", new String[]{
                "Dice10K est gratuit, libre, hors ligne et sans publicité. Si l’application vous plaît, vous pouvez soutenir son développement sur GitHub Sponsors :",
                "Dice10K is free, open source, offline, and ad-free. If you enjoy the app, you can support its development on GitHub Sponsors:",
                "Dice10K es gratuito, de código abierto, sin conexión y sin anuncios. Si te gusta la aplicación, puedes apoyar su desarrollo en GitHub Sponsors:",
                "Dice10K è gratuito, open source, offline e senza pubblicità. Se ti piace l’app, puoi sostenere il suo sviluppo su GitHub Sponsors:",
                "Dice10K ist kostenlos, Open Source, offline und werbefrei. Wenn dir die App gefällt, kannst du die Entwicklung über GitHub Sponsors unterstützen:",
                "Dice10K é gratuito, de código aberto, offline e sem anúncios. Se você gosta do app, pode apoiar o desenvolvimento no GitHub Sponsors:",
                "Dice10K is gratis, open source, offline en advertentievrij. Als je de app leuk vindt, kun je de ontwikkeling steunen via GitHub Sponsors:",
                "Dice10K — бесплатное приложение с открытым исходным кодом, без интернета и рекламы. Если оно вам нравится, поддержите разработку на GitHub Sponsors:",
                "Dice10K 免费、开源、完全离线且无广告。如果您喜欢这款应用，可以在 GitHub Sponsors 上支持其开发：",
                "Dice10K は無料・オープンソース・完全オフライン・広告なしのアプリです。気に入っていただけたら GitHub Sponsors で開発をご支援ください："
        });
        TEXT.put("support_github", new String[]{
                "GitHub Sponsors", "GitHub Sponsors", "GitHub Sponsors", "GitHub Sponsors", "GitHub Sponsors",
                "GitHub Sponsors", "GitHub Sponsors", "GitHub Sponsors", "GitHub Sponsors", "GitHub Sponsors"
        });
        TEXT.put("support_browser_error", new String[]{
                "Impossible d’ouvrir le navigateur.",
                "Unable to open browser.",
                "No se pudo abrir el navegador.",
                "Impossibile aprire il browser.",
                "Browser konnte nicht geöffnet werden.",
                "Não foi possível abrir o navegador.",
                "Kan de browser niet openen.",
                "Не удалось открыть браузер.",
                "无法打开浏览器。",
                "ブラウザを開けませんでした。"
        });
        TEXT.put("close", new String[]{
                "Fermer", "Close", "Cerrar", "Chiudi", "Schließen",
                "Fechar", "Sluiten", "Закрыть", "关闭", "閉じる"
        });
    }

    private GameDatabase database;
    private int language;
    private EditText[] playerNameFields;
    private NumberPicker playerCountPicker;
    private long currentGameId = -1;
    private boolean onHomeScreen = true;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(BACKGROUND);
        getWindow().setNavigationBarColor(BACKGROUND);
        getWindow().setSoftInputMode(
                android.view.WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE);
        database = new GameDatabase(this);
        language = getPreferences(MODE_PRIVATE).getInt("language", defaultLanguage());
        if (state != null) {
            language = state.getInt("language", language);
            currentGameId = state.getLong("game_id", -1);
        }
        if (language < 0 || language >= LANGUAGE_COUNT) language = defaultLanguage();
        if (currentGameId >= 0) {
            showGame(currentGameId);
        } else {
            showHome();
        }
    }

    private int defaultLanguage() {
        String code = Locale.getDefault().getLanguage();
        for (int i = 0; i < LANGUAGE_TAGS.length; i++) {
            if (LANGUAGE_TAGS[i].equals(code)) return i;
        }
        return 1;
    }

    @Override
    protected void onSaveInstanceState(Bundle out) {
        out.putInt("language", language);
        out.putLong("game_id", currentGameId);
        super.onSaveInstanceState(out);
    }

    @Override
    protected void onDestroy() {
        if (database != null) database.close();
        super.onDestroy();
    }

    @SuppressWarnings("deprecation")
    @Override
    public void onBackPressed() {
        if (!onHomeScreen) {
            showHome();
            return;
        }
        super.onBackPressed();
    }

    private String t(String key) {
        String[] values = TEXT.get(key);
        return (values == null || language < 0 || language >= values.length) ? key : values[language];
    }

    private void setScreen(LinearLayout content) {
        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        scroll.setBackgroundColor(BACKGROUND);
        if (Build.VERSION.SDK_INT >= 35) {
            scroll.setOnApplyWindowInsetsListener((view, insets) -> {
                android.graphics.Insets bars = insets.getInsets(
                        android.view.WindowInsets.Type.systemBars()
                                | android.view.WindowInsets.Type.displayCutout());
                view.setPadding(0, bars.top, 0, bars.bottom);
                return insets;
            });
        }
        scroll.addView(content);
        setContentView(scroll);
        if (Build.VERSION.SDK_INT >= 35) scroll.requestApplyInsets();
    }

    private LinearLayout page() {
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(dp(24), dp(24), dp(24), dp(32));
        layout.setBackgroundColor(BACKGROUND);
        return layout;
    }

    private void heading(LinearLayout layout, String title, String subtitle) {
        TextView titleView = text(title, 30, INK, true);
        titleView.setPadding(0, dp(12), 0, dp(6));
        layout.addView(titleView);
        if (subtitle != null) {
            TextView subtitleView = text(subtitle, 15, MUTED, false);
            subtitleView.setPadding(0, 0, 0, dp(18));
            layout.addView(subtitleView);
        }
    }

    private TextView text(String value, int size, int color, boolean bold) {
        TextView view = new TextView(this);
        view.setText(value);
        view.setTextSize(size);
        view.setTextColor(color);
        if (bold) view.setTypeface(null, android.graphics.Typeface.BOLD);
        return view;
    }

    private void section(LinearLayout layout, String value) {
        TextView view = text(value, 19, INK, true);
        view.setPadding(0, dp(22), 0, dp(10));
        layout.addView(view);
    }

    private void button(LinearLayout layout, String label, boolean primary, Runnable action) {
        TextView view = text(label, 16, primary ? WHITE : GREEN, true);
        view.setGravity(Gravity.CENTER);
        view.setMinHeight(dp(52));
        view.setPadding(dp(16), dp(12), dp(16), dp(12));
        view.setBackground(round(primary ? GREEN : WHITE, 14, primary ? GREEN : LINE));
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        params.setMargins(0, dp(7), 0, dp(7));
        layout.addView(view, params);
        view.setOnClickListener(v -> action.run());
    }

    private TextView compactButton(String label, boolean primary) {
        TextView view = text(label, 15, primary ? WHITE : GREEN, true);
        view.setGravity(Gravity.CENTER);
        view.setMinHeight(dp(48));
        view.setPadding(dp(16), dp(10), dp(16), dp(10));
        view.setBackground(round(primary ? GREEN : WHITE, 12, primary ? GREEN : LINE));
        return view;
    }

    private android.graphics.drawable.GradientDrawable round(int color, int radius, int stroke) {
        android.graphics.drawable.GradientDrawable drawable =
                new android.graphics.drawable.GradientDrawable();
        drawable.setColor(color);
        drawable.setCornerRadius(dp(radius));
        drawable.setStroke(dp(1), stroke);
        return drawable;
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }

    private EditText input(String hint, int inputType, int maxLength) {
        EditText edit = new EditText(this);
        edit.setSingleLine(true);
        edit.setTextSize(16);
        edit.setTextColor(INK);
        edit.setHintTextColor(MUTED);
        edit.setHint(hint);
        edit.setInputType(inputType);
        edit.setFilters(new InputFilter[]{new InputFilter.LengthFilter(maxLength)});
        edit.setPadding(dp(14), dp(10), dp(14), dp(10));
        edit.setBackground(round(WHITE, 12, LINE));
        return edit;
    }

    private void showHome() {
        onHomeScreen = true;
        currentGameId = -1;
        LinearLayout layout = page();
        addLanguageControl(layout);
        heading(layout, t("home"), t("tagline"));

        List<GameDatabase.Game> active = database.games("active", 1);
        section(layout, t("resume"));
        if (active.isEmpty()) {
            TextView empty = text(t("no_active"), 15, MUTED, false);
            empty.setPadding(0, dp(8), 0, dp(8));
            layout.addView(empty);
        } else {
            GameDatabase.Game game = active.get(0);
            button(layout, t("resume"), true, () -> showGame(game.id));
        }
        button(layout, t("new_game"), active.isEmpty(), this::showSetup);
        button(layout, t("recent"), false, this::showHistory);
        button(layout, t("rules"), false, this::showRules);
        addSupportButton(layout);
        setScreen(layout);
    }

    private void addSupportButton(LinearLayout layout) {
        TextView support = text(t("support"), 14, SUPPORT_ACCENT, true);
        support.setGravity(Gravity.CENTER);
        support.setMinHeight(dp(42));
        support.setPadding(dp(20), dp(8), dp(20), dp(8));
        support.setBackground(round(SUPPORT_BG, 21, SUPPORT_LINE));
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        params.gravity = Gravity.CENTER_HORIZONTAL;
        params.setMargins(0, dp(18), 0, dp(4));
        layout.addView(support, params);
        support.setOnClickListener(v -> showSupportDialog());
    }

    private void showSupportDialog() {
        LinearLayout container = new LinearLayout(this);
        container.setOrientation(LinearLayout.VERTICAL);
        container.setPadding(dp(24), dp(10), dp(24), dp(8));

        TextView intro = text(t("support_message"), 14, MUTED, false);
        intro.setLineSpacing(dp(3), 1f);
        intro.setPadding(0, 0, 0, dp(14));
        container.addView(intro);

        button(container, "♥  " + t("support_github"), true, () -> openExternalUrl(GITHUB_SPONSORS_URL));

        new AlertDialog.Builder(this)
                .setTitle(t("support_title"))
                .setView(container)
                .setNegativeButton(t("close"), null)
                .show();
    }

    private void openExternalUrl(String url) {
        if (url == null) {
            toast(t("support_browser_error"));
            return;
        }
        Uri uri = Uri.parse(url);
        if (!"https".equalsIgnoreCase(uri.getScheme()) || uri.getHost() == null || uri.getHost().isEmpty()) {
            toast(t("support_browser_error"));
            return;
        }
        try {
            Intent intent = new Intent(Intent.ACTION_VIEW, uri);
            intent.addCategory(Intent.CATEGORY_BROWSABLE);
            startActivity(intent);
        } catch (ActivityNotFoundException | SecurityException exception) {
            toast(t("support_browser_error"));
        }
    }

    private void addLanguageControl(LinearLayout layout) {
        String[] names = TEXT.get("language_names");
        if (names == null || names.length != LANGUAGE_COUNT) return;
        String[] options = new String[LANGUAGE_COUNT];
        for (int i = 0; i < LANGUAGE_COUNT; i++) {
            options[i] = LANGUAGE_FLAGS[i] + "  " + names[i];
        }

        LinearLayout row = new LinearLayout(this);
        row.setGravity(Gravity.END);
        TextView control = text(LANGUAGE_FLAGS[language], 21, INK, false);
        control.setGravity(Gravity.CENTER);
        control.setMinWidth(dp(44));
        control.setMinHeight(dp(40));
        control.setPadding(dp(6), 0, dp(6), 0);
        control.setBackground(round(WHITE, 12, LINE));
        control.setContentDescription(t("language"));
        row.addView(control);
        row.setPadding(0, 0, 0, dp(4));
        layout.addView(row);
        control.setOnClickListener(v -> new AlertDialog.Builder(this)
                .setTitle(t("language"))
                .setItems(options, (dialog, which) -> {
                    if (which >= 0 && which < LANGUAGE_COUNT) {
                        language = which;
                        getPreferences(MODE_PRIVATE).edit().putInt("language", language).apply();
                        showHome();
                    }
                })
                .show());
    }

    private void showPlayerDetails(long gameId, GameDatabase.Player player) {
        LinearLayout details = new LinearLayout(this);
        details.setOrientation(LinearLayout.VERTICAL);
        details.setPadding(dp(20), dp(8), dp(20), dp(12));
        List<GameDatabase.Milestone> milestones = database.milestones(gameId, player.id);
        if (milestones.isEmpty()) {
            details.addView(text(t("no_paliers"), 14, MUTED, false));
        } else {
            for (GameDatabase.Milestone milestone : milestones) {
                String line = t("palier") + "  +" + formatScore(milestone.points) + " " +
                        t("points") + "  ·  " + t("total") + ": " +
                        formatScore(milestone.totalAfter) +
                        crosses(milestone.failureMarks) +
                        (milestone.removed ? " · " + t("removed") : "");
                TextView tier = text(line, 14, milestone.removed ? MUTED : INK, false);
                tier.setPadding(0, dp(8), 0, dp(8));
                details.addView(tier);
                View divider = new View(this);
                divider.setBackgroundColor(LINE);
                details.addView(divider, new LinearLayout.LayoutParams(-1, dp(1)));
            }
        }
        ScrollView scroll = new ScrollView(this);
        scroll.addView(details);
        new AlertDialog.Builder(this)
                .setTitle(t("detail_title") + player.name)
                .setMessage(t("total") + ": " + formatScore(player.score))
                .setView(scroll)
                .setPositiveButton("OK", null)
                .show();
    }

    private String formatScore(int score) {
        return String.format(locale(), "%,d", score);
    }

    private void showSetup() {
        onHomeScreen = false;
        LinearLayout layout = page();
        heading(layout, t("new_game"), t("choose_players"));
        section(layout, t("players"));
        playerCountPicker = new NumberPicker(this);
        playerCountPicker.setMinValue(GameDatabase.MIN_PLAYERS);
        playerCountPicker.setMaxValue(GameDatabase.MAX_PLAYERS);
        playerCountPicker.setWrapSelectorWheel(false);
        playerCountPicker.setValue(GameDatabase.MIN_PLAYERS);
        layout.addView(playerCountPicker, new LinearLayout.LayoutParams(-1, dp(110)));
        LinearLayout fields = new LinearLayout(this);
        fields.setOrientation(LinearLayout.VERTICAL);
        layout.addView(fields);
        playerNameFields = new EditText[GameDatabase.MIN_PLAYERS];
        rebuildNameFields(fields, GameDatabase.MIN_PLAYERS, null);
        playerCountPicker.setOnValueChangedListener((picker, oldValue, newValue) ->
                rebuildNameFields(fields, newValue, playerNameFields));
        button(layout, t("start"), true, () -> {
            List<String> names = new ArrayList<>();
            for (int i = 0; i < playerNameFields.length; i++) {
                String name = GameDatabase.sanitizePlayerName(
                        playerNameFields[i].getText().toString(),
                        t("player_default") + (i + 1));
                names.add(name);
            }
            if (names.size() < GameDatabase.MIN_PLAYERS) {
                toast(t("no_players"));
                return;
            }
            showGame(database.createGame(names));
        });
        button(layout, t("back"), false, this::showHome);
        setScreen(layout);
    }

    private void rebuildNameFields(LinearLayout container, int count, EditText[] previous) {
        String[] names = new String[count];
        if (previous != null) {
            for (int i = 0; i < Math.min(previous.length, count); i++) {
                names[i] = previous[i].getText().toString();
            }
        }
        container.removeAllViews();
        playerNameFields = new EditText[count];
        for (int i = 0; i < count; i++) {
            EditText field = input(t("player_default") + (i + 1),
                    InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_FLAG_CAP_WORDS,
                    GameDatabase.MAX_PLAYER_NAME_LENGTH);
            if (names[i] != null) field.setText(names[i]);
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(-1, -2);
            params.setMargins(0, dp(5), 0, dp(5));
            container.addView(field, params);
            playerNameFields[i] = field;
        }
    }

    private void showGame(long gameId) {
        onHomeScreen = false;
        currentGameId = gameId;
        boolean wasFinished = database.isFinished(gameId);
        List<GameDatabase.Theft> thefts = database.resolveExistingTies(gameId);
        boolean winnerShown = !wasFinished && checkWinner(gameId, thefts);
        if (!winnerShown && !thefts.isEmpty()) showTheftPopup(thefts);
        List<GameDatabase.Player> players = database.players(gameId);
        if (players.isEmpty()) {
            showHome();
            return;
        }
        boolean gameFinished = database.isFinished(gameId);
        LinearLayout layout = page();
        layout.setPadding(dp(16), dp(8), dp(16), dp(20));
        int currentPosition = database.currentPlayerPosition(gameId, players.size());
        GameDatabase.Player currentPlayer = players.get(currentPosition);
        TextView currentTurn = text(t("current_turn") + currentPlayer.name, 21, GREEN, true);
        currentTurn.setPadding(dp(14), dp(12), dp(14), dp(12));
        currentTurn.setBackground(round(0xFFEAF4F0, 12, 0xFFD4E7DF));
        layout.addView(currentTurn);
        TextView target = text(t("target"), 13, MUTED, false);
        target.setPadding(dp(14), dp(4), 0, dp(4));
        layout.addView(target);

        if (gameFinished) {
            TextView finished = text(t("finished"), 15, GREEN, true);
            finished.setPadding(0, dp(18), 0, dp(8));
            layout.addView(finished);
        } else {
            TextView recordHeading = text(t("record"), 17, INK, true);
            recordHeading.setPadding(0, dp(8), 0, dp(2));
            layout.addView(recordHeading);
            Spinner playerSpinner = new Spinner(this);
            List<String> playerNames = new ArrayList<>();
            for (GameDatabase.Player player : players) playerNames.add(player.name);
            playerSpinner.setAdapter(adapter(playerNames));
            playerSpinner.setSelection(currentPosition);
            layout.addView(playerSpinner);
            EditText points = input(t("points_hint"),
                    InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_SIGNED,
                    MAX_POINTS_INPUT_LENGTH);
            points.setImeOptions(EditorInfo.IME_ACTION_DONE);
            LinearLayout inputRow = new LinearLayout(this);
            inputRow.setGravity(Gravity.CENTER_VERTICAL);
            LinearLayout.LayoutParams pointsParams = new LinearLayout.LayoutParams(0, -2, 1);
            pointsParams.setMargins(0, dp(4), dp(8), dp(4));
            inputRow.addView(points, pointsParams);
            TextView save = compactButton(t("save_score"), true);
            inputRow.addView(save);
            layout.addView(inputRow);
            Runnable saveScore = () -> {
                int playerPosition = playerSpinner.getSelectedItemPosition();
                if (playerPosition < 0 || playerPosition >= players.size()) return;
                String value = points.getText().toString().trim();
                try {
                    int amount = Integer.parseInt(value);
                    if (amount == 0 || amount < -GameDatabase.MAX_ENTRY_POINTS
                            || amount > GameDatabase.MAX_ENTRY_POINTS) {
                        toast(t("enter_points"));
                        return;
                    }
                    GameDatabase.Player selected = players.get(playerPosition);
                    GameDatabase.EntryResult result = database.addEntry(gameId, selected.id, amount,
                            amount < 0 ? "correction" : "score");
                    points.setText("");
                    if (result.exactGoalFailure) {
                        String message = t("exact_goal_failure");
                        if (result.failureThresholdReached) {
                            message += " " + (result.failurePenalty ? t("three_failures_message") :
                                    t("no_score_to_remove"));
                        }
                        toast(message);
                    } else if (result.openingRejected) {
                        toast(t("need_600"));
                    } else if (result.thefts.isEmpty()) {
                        toast(t("entry_saved"));
                    }
                    if (amount > 0) {
                        database.advanceTurn(gameId, playerPosition, players.size());
                    }
                    boolean winnerAlertShown = checkWinner(gameId, result.thefts);
                    if (!winnerAlertShown && !result.thefts.isEmpty()) showTheftPopup(result.thefts);
                    showGame(gameId);
                } catch (IllegalArgumentException exception) {
                    toast(t("enter_points"));
                }
            };
            save.setOnClickListener(v -> saveScore.run());
            points.setOnEditorActionListener((view, actionId, event) -> {
                if (actionId == EditorInfo.IME_ACTION_DONE) {
                    saveScore.run();
                    return true;
                }
                return false;
            });
            button(layout, t("failure"), false, () -> {
                int playerPosition = playerSpinner.getSelectedItemPosition();
                if (playerPosition < 0 || playerPosition >= players.size()) return;
                GameDatabase.Player selected = players.get(playerPosition);
                GameDatabase.EntryResult result = database.addEntry(gameId, selected.id, 0, "failure");
                database.advanceTurn(gameId, playerPosition, players.size());
                if (!result.thefts.isEmpty()) {
                    showTheftPopup(result.thefts);
                } else if (!result.failureThresholdReached) {
                    toast(t("entry_saved"));
                } else {
                    toast(result.failurePenalty ? t("three_failures_message") :
                            t("no_score_to_remove"));
                }
                showGame(gameId);
            });
        }

        section(layout, t("scoreboard"));
        TextView detailsHint = text(t("tap_details"), 12, MUTED, false);
        detailsHint.setPadding(0, 0, 0, dp(4));
        layout.addView(detailsHint);
        for (int i = 0; i < players.size(); i++) {
            GameDatabase.Player player = players.get(i);
            LinearLayout card = new LinearLayout(this);
            card.setGravity(Gravity.CENTER_VERTICAL);
            card.setPadding(dp(14), dp(9), dp(12), dp(9));
            card.setBackground(round(i == currentPosition ? 0xFFEAF4F0 : WHITE,
                    12, i == currentPosition ? 0xFFD4E7DF : LINE));
            TextView name = text(player.name, 16, INK, true);
            TextView score = text(t("total") + ": " + formatScore(player.score),
                    15, GREEN, true);
            String crossMarks = crosses(Math.min(2,
                    database.currentFailureMarks(gameId, player.id)));
            TextView details = text(t("details"), 12, MUTED, true);
            card.addView(name, new LinearLayout.LayoutParams(0, -2, 1));
            card.addView(score);
            if (!crossMarks.isEmpty()) {
                TextView spacedCrosses = text("  " + crossMarks, 14, 0xFFB54747, true);
                card.addView(spacedCrosses);
            }
            LinearLayout.LayoutParams detailsParams = new LinearLayout.LayoutParams(-2, -2);
            detailsParams.setMargins(dp(10), 0, 0, 0);
            card.addView(details, detailsParams);
            LinearLayout.LayoutParams cardParams = new LinearLayout.LayoutParams(-1, -2);
            cardParams.setMargins(0, dp(3), 0, dp(3));
            layout.addView(card, cardParams);
            card.setFocusable(true);
            card.setContentDescription(t("detail_title") + player.name);
            card.setOnClickListener(v -> showPlayerDetails(gameId, player));
        }

        section(layout, t("evolution"));
        List<GameDatabase.Entry> entries = database.entries(gameId);
        if (entries.isEmpty()) {
            layout.addView(text(t("nothing_yet"), 14, MUTED, false));
        }
        for (GameDatabase.Entry entry : entries) {
            LinearLayout row = new LinearLayout(this);
            row.setOrientation(LinearLayout.VERTICAL);
            row.setPadding(0, dp(10), 0, dp(10));
            TextView detail = text(entry.playerName + "  ·  " + entryLabel(entry) +
                    (entry.points == 0 ? "" : "  " + (entry.points > 0 ? "+" : "") + entry.points +
                            " " + t("points")) + "  ·  " + t("total") + ": " +
                    formatScore(entry.totalAfter), 15, INK, false);
            row.addView(detail);
            TextView date = text(DateFormat.getDateTimeInstance(DateFormat.SHORT,
                    DateFormat.SHORT, locale()).format(new Date(entry.createdAt)), 12, MUTED, false);
            date.setPadding(0, dp(3), 0, 0);
            row.addView(date);
            layout.addView(row);
            View divider = new View(this);
            divider.setBackgroundColor(LINE);
            layout.addView(divider, new LinearLayout.LayoutParams(-1, dp(1)));
            if (!gameFinished) {
                TextView undo = text(t("undo"), 14, GREEN, true);
                undo.setGravity(Gravity.END | Gravity.CENTER_VERTICAL);
                undo.setPadding(0, dp(8), 0, dp(4));
                layout.addView(undo);
                undo.setOnClickListener(v -> confirmDelete(entry.id, gameId));
            }
        }
        button(layout, t("back"), false, this::showHome);
        setScreen(layout);
    }

    private String entryLabel(GameDatabase.Entry entry) {
        if (entry.kind.equals("failure")) return t("failure_event");
        if (entry.kind.equals("correction")) return t("correction");
        if (entry.kind.equals("theft")) return t("theft");
        if (entry.kind.equals("three_failures")) return t("three_failures");
        if (entry.kind.equals("legacy_theft")) return t("legacy_theft");
        if (entry.kind.equals("opening_ignored")) return t("opening_ignored");
        return t("scoreboard");
    }

    private String crosses(int count) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < count; i++) result.append("  X");
        return result.toString();
    }

    private boolean checkWinner(long gameId, List<GameDatabase.Theft> thefts) {
        List<GameDatabase.Player> players = database.players(gameId);
        for (GameDatabase.Player player : players) {
            if (player.score == TARGET_SCORE) {
                database.finishGame(gameId, player.id);
                String message = t("wins") + " " + player.name + "!";
                if (!thefts.isEmpty()) message += "\n\n" + theftPopupMessage(thefts);
                new AlertDialog.Builder(this)
                        .setTitle(t("finished"))
                        .setMessage(message)
                        .setPositiveButton("OK", (dialog, which) -> showGame(gameId))
                        .show();
                return true;
            }
        }
        return false;
    }

    private String theftPopupMessage(List<GameDatabase.Theft> thefts) {
        StringBuilder message = new StringBuilder(t("theft_popup_intro"));
        for (GameDatabase.Theft theft : thefts) {
            message.append("\n\n").append(String.format(locale(), t("theft_popup_item"),
                    theft.playerWhoReachedTotal, theft.playerWhoLostPoints,
                    formatScore(theft.pointsRemoved)));
        }
        return message.toString();
    }

    private void showTheftPopup(List<GameDatabase.Theft> thefts) {
        new AlertDialog.Builder(this)
                .setTitle(t("theft_popup_title"))
                .setMessage(theftPopupMessage(thefts))
                .setPositiveButton("OK", null)
                .show();
    }

    private void confirmDelete(long entryId, long gameId) {
        new AlertDialog.Builder(this)
                .setMessage(t("confirm_undo"))
                .setNegativeButton(t("cancel"), null)
                .setPositiveButton(t("confirm"), (dialog, which) -> {
                    if (database.deleteEntry(entryId, gameId)) {
                        showGame(gameId);
                    } else {
                        toast(t("finished"));
                    }
                })
                .show();
    }

    private void showHistory() {
        onHomeScreen = false;
        LinearLayout layout = page();
        heading(layout, t("recent"), null);
        List<GameDatabase.Game> games = database.games(null, 30);
        if (games.isEmpty()) layout.addView(text(t("no_history"), 15, MUTED, false));
        for (GameDatabase.Game game : games) {
            String status = game.status.equals("finished") ?
                    t("history_winner") + database.playerName(game.winnerId) : t("ongoing");
            String title = t("game") + " · " +
                    DateFormat.getDateTimeInstance(DateFormat.MEDIUM, DateFormat.SHORT, locale())
                            .format(new Date(game.createdAt));
            LinearLayout row = new LinearLayout(this);
            row.setGravity(Gravity.CENTER_VERTICAL);
            LinearLayout.LayoutParams rowParams = new LinearLayout.LayoutParams(-1, -2);
            rowParams.setMargins(0, dp(7), 0, dp(7));
            layout.addView(row, rowParams);

            TextView gameButton = text(title + "\n" + status, 15, GREEN, true);
            gameButton.setGravity(Gravity.CENTER_VERTICAL);
            gameButton.setMinHeight(dp(56));
            gameButton.setPadding(dp(16), dp(10), dp(12), dp(10));
            gameButton.setBackground(round(WHITE, 14, LINE));
            row.addView(gameButton, new LinearLayout.LayoutParams(0, -2, 1));
            gameButton.setOnClickListener(v -> showGame(game.id));

            ImageButton deleteButton = new ImageButton(this);
            deleteButton.setImageResource(R.drawable.ic_delete);
            deleteButton.setScaleType(android.widget.ImageView.ScaleType.CENTER_INSIDE);
            deleteButton.setPadding(dp(13), dp(13), dp(13), dp(13));
            deleteButton.setBackground(round(WHITE, 14, LINE));
            deleteButton.setContentDescription(game.status.equals("finished") ?
                    t("delete_game") : t("abandon_game"));
            LinearLayout.LayoutParams deleteParams = new LinearLayout.LayoutParams(
                    dp(56), dp(56));
            deleteParams.setMargins(dp(8), 0, 0, 0);
            row.addView(deleteButton, deleteParams);
            deleteButton.setOnClickListener(v -> confirmDeleteGame(game.id));
        }
        button(layout, t("back"), false, this::showHome);
        setScreen(layout);
    }

    private void confirmDeleteGame(long gameId) {
        boolean finished = database.isFinished(gameId);
        new AlertDialog.Builder(this)
                .setTitle(finished ? t("delete_game") : t("abandon_game"))
                .setMessage(t("confirm_delete_game"))
                .setNegativeButton(t("cancel_action"), null)
                .setPositiveButton(t("confirm"), (dialog, which) -> {
                    if (database.deleteGame(gameId)) {
                        if (currentGameId == gameId) currentGameId = -1;
                        showHistory();
                    } else {
                        toast(t("game_not_found"));
                    }
                })
                .show();
    }

    private void showRules() {
        onHomeScreen = false;
        LinearLayout layout = page();
        heading(layout, t("rules"), t("rules_intro"));
        for (String block : t("rules_body").split("\n\n")) {
            int titleEnd = block.indexOf('\n');
            if (titleEnd < 0) titleEnd = block.length();
            LinearLayout card = new LinearLayout(this);
            card.setOrientation(LinearLayout.VERTICAL);
            card.setPadding(dp(16), dp(13), dp(16), dp(13));
            card.setBackground(round(WHITE, 14, LINE));
            TextView title = text(block.substring(0, titleEnd), 15, GREEN, true);
            card.addView(title);
            if (titleEnd < block.length()) {
                TextView body = text(block.substring(titleEnd + 1), 14, INK, false);
                body.setLineSpacing(dp(4), 1f);
                body.setPadding(0, dp(5), 0, 0);
                card.addView(body);
            }
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(-1, -2);
            params.setMargins(0, dp(4), 0, dp(4));
            layout.addView(card, params);
        }
        button(layout, t("back"), false, this::showHome);
        setScreen(layout);
    }

    private ArrayAdapter<String> adapter(List<String> values) {
        ArrayAdapter<String> result = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, values);
        result.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        return result;
    }

    private Locale locale() {
        if (language >= 0 && language < LANGUAGE_TAGS.length) {
            return Locale.forLanguageTag(LANGUAGE_TAGS[language]);
        }
        return Locale.FRENCH;
    }

    private void toast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}
