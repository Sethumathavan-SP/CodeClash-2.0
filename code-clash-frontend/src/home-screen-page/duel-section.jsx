import { useNavigate } from 'react-router-dom';
import { useMatchSocket } from '../context/MatchSocketContext';
import duelImage from "../assets/home-page-assert/duel-image.jfif";

export function DuelBar() {
    const navigate = useNavigate();
    const { startMatch } = useMatchSocket();
    const handleStartMatch = () => {
        startMatch();
        navigate('/queue');
    };
    return (
        <div className="duel-bar">
            <img src={duelImage} />
            <button onClick={handleStartMatch} id="btn-start-arena">
                Start Arena
            </button>
        </div>
    );
}