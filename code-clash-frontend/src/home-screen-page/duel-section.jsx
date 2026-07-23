import { useNavigate } from 'react-router-dom';
import duelImage from "../assets/home-page-assert/duel-image.jfif";

export function DuelBar() {
    const navigate = useNavigate();
    return (
        <div className="duel-bar">
            <img src={duelImage} />
            <button onClick={() => navigate('/queue')} id="btn-start-arena">
                Start Arena
            </button>
        </div>
    );
}